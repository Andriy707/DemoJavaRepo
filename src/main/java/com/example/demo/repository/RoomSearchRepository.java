package com.example.demo.repository;

import com.example.demo.model.RoomDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

/**
 * Elasticsearch Repository for Room search functionality.
 */
@Repository
public interface RoomSearchRepository extends ElasticsearchRepository<RoomDocument, String> {

    List<RoomDocument> findByRoomType(String roomType);

    List<RoomDocument> findByHotelCity(String city);

    List<RoomDocument> findByPricePerNightBetween(BigDecimal minPrice, BigDecimal maxPrice);

    List<RoomDocument> findByIsAvailableTrue();

    List<RoomDocument> findByHotelCityAndRoomType(String city, String roomType);

    List<RoomDocument> findByCapacityGreaterThanEqual(Integer capacity);
}

