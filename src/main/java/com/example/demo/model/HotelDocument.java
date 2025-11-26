package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

/**
 * Elasticsearch document for Hotel search functionality.
 * Index name: hotels
 */
@Document(indexName = "hotels")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class HotelDocument {

    @Id
    private String id;

    @Field(type = FieldType.Text, name = "name")
    private String name;

    @Field(type = FieldType.Text, name = "address")
    private String address;

    @Field(type = FieldType.Keyword, name = "city")
    private String city;

    @Field(type = FieldType.Keyword, name = "country")
    private String country;

    @Field(type = FieldType.Text, name = "phone_number")
    private String phoneNumber;

    @Field(type = FieldType.Text, name = "email")
    private String email;

    @Field(type = FieldType.Integer, name = "star_rating")
    private Integer starRating;

    @Field(type = FieldType.Text, name = "description")
    private String description;

    @Field(type = FieldType.Boolean, name = "is_active")
    private Boolean isActive;

    /**
     * Create a HotelDocument from a Hotel entity
     */
    public static HotelDocument fromEntity(Hotel hotel) {
        HotelDocument doc = new HotelDocument();
        doc.setId(hotel.getId() != null ? hotel.getId().toString() : null);
        doc.setName(hotel.getName());
        doc.setAddress(hotel.getAddress());
        doc.setCity(hotel.getCity());
        doc.setCountry(hotel.getCountry());
        doc.setPhoneNumber(hotel.getPhoneNumber());
        doc.setEmail(hotel.getEmail());
        doc.setStarRating(hotel.getStarRating());
        doc.setDescription(hotel.getDescription());
        doc.setIsActive(hotel.getIsActive());
        return doc;
    }
}

