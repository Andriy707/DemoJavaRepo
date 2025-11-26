package com.example.demo.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka consumer for booking events.
 * Listens to booking-events topic.
 */
@Component
@Slf4j
public class BookingEventConsumer {

    @KafkaListener(topics = "${kafka.topics.booking-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeBookingEvent(String message) {
        log.info("Received booking event: {}", message);
        
        // Process booking event
        if (message.contains("BOOKING_CREATED")) {
            log.info("Processing booking creation event");
            // Add business logic here (e.g., update analytics, send confirmation)
        } else if (message.contains("BOOKING_CANCELLED")) {
            log.info("Processing booking cancellation event");
            // Add business logic here (e.g., free up room, refund process)
        } else if (message.contains("BOOKING_STATUS_CHANGED")) {
            log.info("Processing booking status change event");
            // Add business logic here (e.g., update room availability)
        }
    }
}

