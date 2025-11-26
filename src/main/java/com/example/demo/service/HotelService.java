package com.example.demo.service;

import com.example.demo.model.Hotel;
import com.example.demo.model.HotelDocument;
import com.example.demo.repository.HotelRepository;
import com.example.demo.repository.HotelSearchRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

/**
 * Service layer for Hotel management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class HotelService {

    private final HotelRepository hotelRepository;
    private final HotelSearchRepository hotelSearchRepository;

    public Hotel createHotel(Hotel hotel) {
        log.info("Creating hotel: {}", hotel.getName());
        
        if (hotelRepository.existsByName(hotel.getName())) {
            throw new IllegalArgumentException("Hotel with this name already exists");
        }

        Hotel savedHotel = hotelRepository.save(hotel);
        
        // Index in Elasticsearch
        HotelDocument hotelDocument = HotelDocument.fromEntity(savedHotel);
        hotelSearchRepository.save(hotelDocument);
        
        log.info("Hotel created with ID: {}", savedHotel.getId());
        return savedHotel;
    }

    @Transactional(readOnly = true)
    public Optional<Hotel> getHotelById(Long id) {
        return hotelRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Hotel> getHotelsByCity(String city) {
        return hotelRepository.findByCity(city);
    }

    @Transactional(readOnly = true)
    public List<Hotel> getActiveHotels() {
        return hotelRepository.findByIsActiveTrue();
    }

    public Hotel updateHotel(Long id, Hotel hotelDetails) {
        log.info("Updating hotel with ID: {}", id);
        
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Hotel not found with ID: " + id));

        hotel.setName(hotelDetails.getName());
        hotel.setAddress(hotelDetails.getAddress());
        hotel.setCity(hotelDetails.getCity());
        hotel.setCountry(hotelDetails.getCountry());
        hotel.setPhoneNumber(hotelDetails.getPhoneNumber());
        hotel.setEmail(hotelDetails.getEmail());
        hotel.setStarRating(hotelDetails.getStarRating());
        hotel.setDescription(hotelDetails.getDescription());
        hotel.setIsActive(hotelDetails.getIsActive());

        Hotel updatedHotel = hotelRepository.save(hotel);
        
        // Update in Elasticsearch
        HotelDocument hotelDocument = HotelDocument.fromEntity(updatedHotel);
        hotelSearchRepository.save(hotelDocument);
        
        return updatedHotel;
    }

    public void deleteHotel(Long id) {
        log.info("Deleting hotel with ID: {}", id);
        
        Hotel hotel = hotelRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Hotel not found with ID: " + id));

        hotelRepository.delete(hotel);
        hotelSearchRepository.deleteById(id.toString());
        
        log.info("Hotel deleted with ID: {}", id);
    }

    @Transactional(readOnly = true)
    public List<HotelDocument> searchHotelsByName(String name) {
        return hotelSearchRepository.findByNameContainingIgnoreCase(name);
    }

    @Transactional(readOnly = true)
    public List<HotelDocument> searchHotelsByCityAndRating(String city, Integer minRating) {
        return hotelSearchRepository.findByCityAndStarRatingGreaterThanEqual(city, minRating);
    }
}

