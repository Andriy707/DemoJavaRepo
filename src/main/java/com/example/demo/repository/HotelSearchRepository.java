package com.example.demo.repository;

import com.example.demo.model.HotelDocument;
import org.springframework.data.elasticsearch.repository.ElasticsearchRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Elasticsearch Repository for Hotel search functionality.
 */
@Repository
public interface HotelSearchRepository extends ElasticsearchRepository<HotelDocument, String> {

    List<HotelDocument> findByCity(String city);

    List<HotelDocument> findByCountry(String country);

    List<HotelDocument> findByStarRating(Integer starRating);

    List<HotelDocument> findByNameContainingIgnoreCase(String name);

    List<HotelDocument> findByCityAndStarRatingGreaterThanEqual(String city, Integer starRating);
}

