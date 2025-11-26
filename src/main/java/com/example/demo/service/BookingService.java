package com.example.demo.service;

import com.example.demo.model.Booking;
import com.example.demo.model.Customer;
import com.example.demo.model.Room;
import com.example.demo.repository.BookingRepository;
import com.example.demo.repository.CustomerRepository;
import com.example.demo.repository.RoomRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Booking management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final CustomerRepository customerRepository;
    private final KafkaTemplate<String, String> kafkaTemplate;

    @Value("${kafka.topics.booking-events}")
    private String bookingEventsTopic;

    @Value("${kafka.topics.notification-events}")
    private String notificationEventsTopic;

    public Booking createBooking(Booking booking, Long roomId, Long customerId) {
        log.info("Creating booking for room ID: {} and customer ID: {}", roomId, customerId);
        
        // Validate room
        Room room = roomRepository.findById(roomId)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with ID: " + roomId));

        if (!room.getIsAvailable()) {
            throw new IllegalArgumentException("Room is not available");
        }

        // Validate customer
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found with ID: " + customerId));

        // Check for conflicting bookings
        List<Booking> conflicts = bookingRepository.findConflictingBookings(
                roomId, booking.getCheckInDate(), booking.getCheckOutDate());

        if (!conflicts.isEmpty()) {
            throw new IllegalArgumentException("Room is already booked for the selected dates");
        }

        // Calculate total price
        long nights = ChronoUnit.DAYS.between(booking.getCheckInDate(), booking.getCheckOutDate());
        booking.setTotalPrice(room.getPricePerNight().multiply(java.math.BigDecimal.valueOf(nights)));

        booking.setRoom(room);
        booking.setCustomer(customer);
        booking.setBookingStatus(Booking.BookingStatus.CONFIRMED);

        Booking savedBooking = bookingRepository.save(booking);
        
        // Publish booking creation event to Kafka
        String bookingMessage = String.format("BOOKING_CREATED: Reference=%s, Room=%s, Customer=%s %s, CheckIn=%s, CheckOut=%s", 
                                             savedBooking.getBookingReference(),
                                             room.getRoomNumber(),
                                             customer.getFirstName(), customer.getLastName(),
                                             savedBooking.getCheckInDate(),
                                             savedBooking.getCheckOutDate());
        kafkaTemplate.send(bookingEventsTopic, bookingMessage);
        
        // Publish notification event
        String notificationMessage = String.format("BOOKING_CONFIRMATION_EMAIL: To=%s, BookingRef=%s", 
                                                  customer.getEmail(), savedBooking.getBookingReference());
        kafkaTemplate.send(notificationEventsTopic, notificationMessage);
        
        log.info("Booking created with reference: {}", savedBooking.getBookingReference());
        return savedBooking;
    }

    @Transactional(readOnly = true)
    public Optional<Booking> getBookingById(Long id) {
        return bookingRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public Optional<Booking> getBookingByReference(String reference) {
        return bookingRepository.findByBookingReference(reference);
    }

    @Transactional(readOnly = true)
    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsByCustomerId(Long customerId) {
        return bookingRepository.findByCustomerId(customerId);
    }

    @Transactional(readOnly = true)
    public List<Booking> getBookingsByRoomId(Long roomId) {
        return bookingRepository.findByRoomId(roomId);
    }

    public Booking updateBookingStatus(Long id, Booking.BookingStatus newStatus) {
        log.info("Updating booking status for ID: {} to {}", id, newStatus);
        
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with ID: " + id));

        Booking.BookingStatus oldStatus = booking.getBookingStatus();
        booking.setBookingStatus(newStatus);

        Booking updatedBooking = bookingRepository.save(booking);
        
        // Publish booking status change event
        String message = String.format("BOOKING_STATUS_CHANGED: Reference=%s, OldStatus=%s, NewStatus=%s", 
                                      updatedBooking.getBookingReference(), oldStatus, newStatus);
        kafkaTemplate.send(bookingEventsTopic, message);
        
        return updatedBooking;
    }

    public Booking cancelBooking(Long id) {
        log.info("Cancelling booking with ID: {}", id);
        
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Booking not found with ID: " + id));

        if (booking.getBookingStatus() == Booking.BookingStatus.CANCELLED) {
            throw new IllegalArgumentException("Booking is already cancelled");
        }

        booking.setBookingStatus(Booking.BookingStatus.CANCELLED);
        Booking cancelledBooking = bookingRepository.save(booking);
        
        // Publish cancellation event
        String message = String.format("BOOKING_CANCELLED: Reference=%s, Customer=%s", 
                                      cancelledBooking.getBookingReference(),
                                      cancelledBooking.getCustomer().getEmail());
        kafkaTemplate.send(bookingEventsTopic, message);
        
        // Publish notification event
        String notificationMessage = String.format("BOOKING_CANCELLATION_EMAIL: To=%s, BookingRef=%s", 
                                                  cancelledBooking.getCustomer().getEmail(),
                                                  cancelledBooking.getBookingReference());
        kafkaTemplate.send(notificationEventsTopic, notificationMessage);
        
        log.info("Booking cancelled with reference: {}", cancelledBooking.getBookingReference());
        return cancelledBooking;
    }

    @Transactional(readOnly = true)
    public boolean isRoomAvailable(Long roomId, LocalDate checkIn, LocalDate checkOut) {
        List<Booking> conflicts = bookingRepository.findConflictingBookings(roomId, checkIn, checkOut);
        return conflicts.isEmpty();
    }
}

