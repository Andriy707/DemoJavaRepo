package com.example.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.elasticsearch.annotations.Document;
import org.springframework.data.elasticsearch.annotations.Field;
import org.springframework.data.elasticsearch.annotations.FieldType;

import java.math.BigDecimal;

/**
 * Elasticsearch document for Room search functionality.
 * Index name: rooms
 */
@Document(indexName = "rooms")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoomDocument {

    @Id
    private String id;

    @Field(type = FieldType.Text, name = "room_number")
    private String roomNumber;

    @Field(type = FieldType.Keyword, name = "room_type")
    private String roomType;

    @Field(type = FieldType.Double, name = "price_per_night")
    private BigDecimal pricePerNight;

    @Field(type = FieldType.Integer, name = "capacity")
    private Integer capacity;

    @Field(type = FieldType.Text, name = "description")
    private String description;

    @Field(type = FieldType.Boolean, name = "has_wifi")
    private Boolean hasWifi;

    @Field(type = FieldType.Boolean, name = "has_tv")
    private Boolean hasTv;

    @Field(type = FieldType.Boolean, name = "has_air_conditioning")
    private Boolean hasAirConditioning;

    @Field(type = FieldType.Boolean, name = "is_available")
    private Boolean isAvailable;

    @Field(type = FieldType.Long, name = "hotel_id")
    private Long hotelId;

    @Field(type = FieldType.Text, name = "hotel_name")
    private String hotelName;

    @Field(type = FieldType.Keyword, name = "hotel_city")
    private String hotelCity;

    /**
     * Create a RoomDocument from a Room entity
     */
    public static RoomDocument fromEntity(Room room) {
        RoomDocument doc = new RoomDocument();
        doc.setId(room.getId() != null ? room.getId().toString() : null);
        doc.setRoomNumber(room.getRoomNumber());
        doc.setRoomType(room.getRoomType());
        doc.setPricePerNight(room.getPricePerNight());
        doc.setCapacity(room.getCapacity());
        doc.setDescription(room.getDescription());
        doc.setHasWifi(room.getHasWifi());
        doc.setHasTv(room.getHasTv());
        doc.setHasAirConditioning(room.getHasAirConditioning());
        doc.setIsAvailable(room.getIsAvailable());
        if (room.getHotel() != null) {
            doc.setHotelId(room.getHotel().getId());
            doc.setHotelName(room.getHotel().getName());
            doc.setHotelCity(room.getHotel().getCity());
        }
        return doc;
    }
}

