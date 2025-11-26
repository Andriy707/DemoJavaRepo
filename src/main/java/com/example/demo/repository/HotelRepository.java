package com.example.demo.repository;

import com.example.demo.model.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * JPA Repository for Hotel entity.
 */
@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    List<Hotel> findByCity(String city);

    List<Hotel> findByCountry(String country);

    List<Hotel> findByStarRating(Integer starRating);

    List<Hotel> findByIsActiveTrue();

    @Query("SELECT h FROM Hotel h WHERE h.city = :city AND h.starRating >= :minRating")
    List<Hotel> findByCityAndMinStarRating(String city, Integer minRating);

    boolean existsByName(String name);
}

