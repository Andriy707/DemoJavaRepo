package com.example.demo.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * Room entity representing a room in a hotel.
 * Table name: rooms
 */
@Entity
@Table(name = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Room {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Room number is required")
    @Column(name = "room_number", nullable = false)
    private String roomNumber;

    @NotBlank(message = "Room type is required")
    @Column(name = "room_type", nullable = false)
    private String roomType; // e.g., "Single", "Double", "Suite", "Deluxe"

    @NotNull(message = "Price per night is required")
    @Column(name = "price_per_night", nullable = false)
    private BigDecimal pricePerNight;

    @NotNull(message = "Capacity is required")
    @Column(nullable = false)
    private Integer capacity; // Number of guests

    @Column(length = 1000)
    private String description;

    @Column(name = "has_wifi")
    private Boolean hasWifi = true;

    @Column(name = "has_tv")
    private Boolean hasTv = true;

    @Column(name = "has_air_conditioning")
    private Boolean hasAirConditioning = true;

    @Column(name = "is_available")
    private Boolean isAvailable = true;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "hotel_id", nullable = false)
    private Hotel hotel;

    @OneToMany(mappedBy = "room", cascade = CascadeType.ALL)
    private List<Booking> bookings = new ArrayList<>();
}

