package com.example.demo.service;

import com.example.demo.model.Hotel;
import com.example.demo.model.Room;
import com.example.demo.model.RoomDocument;
import com.example.demo.repository.HotelRepository;
import com.example.demo.repository.RoomRepository;
import com.example.demo.repository.RoomSearchRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

/**
 * Service layer for Room management.
 */
@Service
@RequiredArgsConstructor
@Slf4j
@Transactional
public class RoomService {

    private final RoomRepository roomRepository;
    private final HotelRepository hotelRepository;
    private final RoomSearchRepository roomSearchRepository;

    public Room createRoom(Room room, Long hotelId) {
        log.info("Creating room: {} for hotel ID: {}", room.getRoomNumber(), hotelId);
        
        Hotel hotel = hotelRepository.findById(hotelId)
                .orElseThrow(() -> new IllegalArgumentException("Hotel not found with ID: " + hotelId));

        room.setHotel(hotel);
        Room savedRoom = roomRepository.save(room);
        
        // Index in Elasticsearch
        RoomDocument roomDocument = RoomDocument.fromEntity(savedRoom);
        roomSearchRepository.save(roomDocument);
        
        log.info("Room created with ID: {}", savedRoom.getId());
        return savedRoom;
    }

    @Transactional(readOnly = true)
    public Optional<Room> getRoomById(Long id) {
        return roomRepository.findById(id);
    }

    @Transactional(readOnly = true)
    public List<Room> getAllRooms() {
        return roomRepository.findAll();
    }

    @Transactional(readOnly = true)
    public List<Room> getRoomsByHotelId(Long hotelId) {
        return roomRepository.findByHotelId(hotelId);
    }

    @Transactional(readOnly = true)
    public List<Room> getAvailableRooms() {
        return roomRepository.findByIsAvailableTrue();
    }

    @Transactional(readOnly = true)
    public List<Room> getAvailableRoomsByCity(String city) {
        return roomRepository.findAvailableRoomsByCity(city);
    }

    public Room updateRoom(Long id, Room roomDetails) {
        log.info("Updating room with ID: {}", id);
        
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with ID: " + id));

        room.setRoomNumber(roomDetails.getRoomNumber());
        room.setRoomType(roomDetails.getRoomType());
        room.setPricePerNight(roomDetails.getPricePerNight());
        room.setCapacity(roomDetails.getCapacity());
        room.setDescription(roomDetails.getDescription());
        room.setHasWifi(roomDetails.getHasWifi());
        room.setHasTv(roomDetails.getHasTv());
        room.setHasAirConditioning(roomDetails.getHasAirConditioning());
        room.setIsAvailable(roomDetails.getIsAvailable());

        Room updatedRoom = roomRepository.save(room);
        
        // Update in Elasticsearch
        RoomDocument roomDocument = RoomDocument.fromEntity(updatedRoom);
        roomSearchRepository.save(roomDocument);
        
        return updatedRoom;
    }

    public void deleteRoom(Long id) {
        log.info("Deleting room with ID: {}", id);
        
        Room room = roomRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Room not found with ID: " + id));

        roomRepository.delete(room);
        roomSearchRepository.deleteById(id.toString());
        
        log.info("Room deleted with ID: {}", id);
    }

    @Transactional(readOnly = true)
    public List<RoomDocument> searchRoomsByPriceRange(BigDecimal minPrice, BigDecimal maxPrice) {
        return roomSearchRepository.findByPricePerNightBetween(minPrice, maxPrice);
    }

    @Transactional(readOnly = true)
    public List<RoomDocument> searchRoomsByCityAndType(String city, String roomType) {
        return roomSearchRepository.findByHotelCityAndRoomType(city, roomType);
    }
}

