package com.example.demo.repository;

import com.example.demo.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * JPA Repository for Room entity.
 */
@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {

    List<Room> findByHotelId(Long hotelId);

    List<Room> findByRoomType(String roomType);

    List<Room> findByIsAvailableTrue();

    List<Room> findByPricePerNightBetween(BigDecimal minPrice, BigDecimal maxPrice);

    @Query("SELECT r FROM Room r WHERE r.hotel.id = :hotelId AND r.isAvailable = true")
    List<Room> findAvailableRoomsByHotel(Long hotelId);

    @Query("SELECT r FROM Room r WHERE r.hotel.city = :city AND r.isAvailable = true")
    List<Room> findAvailableRoomsByCity(String city);
}

