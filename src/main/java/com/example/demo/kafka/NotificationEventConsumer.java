package com.example.demo.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka consumer for notification events.
 * Listens to notification-events topic.
 * Handles email/SMS notification sending.
 */
@Component
@Slf4j
public class NotificationEventConsumer {

    @KafkaListener(topics = "${kafka.topics.notification-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeNotificationEvent(String message) {
        log.info("Received notification event: {}", message);
        
        // Process notification event
        if (message.contains("BOOKING_CONFIRMATION_EMAIL")) {
            log.info("Sending booking confirmation email");
            // Add business logic here (e.g., send email via SMTP or email service)
            String email = extractEmail(message);
            String bookingRef = extractBookingRef(message);
            log.info("Would send confirmation email to {} for booking {}", email, bookingRef);
            
        } else if (message.contains("BOOKING_CANCELLATION_EMAIL")) {
            log.info("Sending booking cancellation email");
            // Add business logic here (e.g., send cancellation email)
            String email = extractEmail(message);
            String bookingRef = extractBookingRef(message);
            log.info("Would send cancellation email to {} for booking {}", email, bookingRef);
        }
    }

    private String extractEmail(String message) {
        // Simple extraction logic
        String[] parts = message.split("To=");
        if (parts.length > 1) {
            return parts[1].split(",")[0].trim();
        }
        return "";
    }

    private String extractBookingRef(String message) {
        // Simple extraction logic
        String[] parts = message.split("BookingRef=");
        if (parts.length > 1) {
            return parts[1].trim();
        }
        return "";
    }
}

