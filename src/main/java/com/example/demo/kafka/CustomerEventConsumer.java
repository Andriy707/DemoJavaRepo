package com.example.demo.kafka;

import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

/**
 * Kafka consumer for customer events.
 * Listens to customer-events topic.
 */
@Component
@Slf4j
public class CustomerEventConsumer {

    @KafkaListener(topics = "${kafka.topics.customer-events}", groupId = "${spring.kafka.consumer.group-id}")
    public void consumeCustomerEvent(String message) {
        log.info("Received customer event: {}", message);
        
        // Process customer event
        if (message.contains("CUSTOMER_CREATED")) {
            log.info("Processing customer creation event");
            // Add business logic here (e.g., send welcome email, create loyalty account)
        } else if (message.contains("CUSTOMER_UPDATED")) {
            log.info("Processing customer update event");
            // Add business logic here (e.g., sync with CRM, update preferences)
        }
    }
}

