package com.example.demo.controller;

import com.example.demo.model.HotelDocument;
import com.example.demo.model.RoomDocument;
import com.example.demo.service.HotelService;
import com.example.demo.service.RoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

/**
 * REST Controller for Elasticsearch search functionality.
 * Provides search endpoints for hotels and rooms.
 */
@RestController
@RequestMapping("/api/search")
@RequiredArgsConstructor
public class SearchController {

    private final HotelService hotelService;
    private final RoomService roomService;

    @GetMapping("/hotels/name")
    public ResponseEntity<List<HotelDocument>> searchHotelsByName(@RequestParam String name) {
        List<HotelDocument> hotels = hotelService.searchHotelsByName(name);
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/hotels/city-rating")
    public ResponseEntity<List<HotelDocument>> searchHotelsByCityAndRating(
            @RequestParam String city,
            @RequestParam Integer minRating) {
        List<HotelDocument> hotels = hotelService.searchHotelsByCityAndRating(city, minRating);
        return ResponseEntity.ok(hotels);
    }

    @GetMapping("/rooms/price-range")
    public ResponseEntity<List<RoomDocument>> searchRoomsByPriceRange(
            @RequestParam BigDecimal minPrice,
            @RequestParam BigDecimal maxPrice) {
        List<RoomDocument> rooms = roomService.searchRoomsByPriceRange(minPrice, maxPrice);
        return ResponseEntity.ok(rooms);
    }

    @GetMapping("/rooms/city-type")
    public ResponseEntity<List<RoomDocument>> searchRoomsByCityAndType(
            @RequestParam String city,
            @RequestParam String roomType) {
        List<RoomDocument> rooms = roomService.searchRoomsByCityAndType(city, roomType);
        return ResponseEntity.ok(rooms);
    }
}

