package com.example.demo.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

/**
 * Kafka configuration class that defines all Kafka topics used by the application.
 */
@Configuration
public class KafkaConfig {

    @Value("${kafka.topics.booking-events}")
    private String bookingEventsTopic;

    @Value("${kafka.topics.customer-events}")
    private String customerEventsTopic;

    @Value("${kafka.topics.notification-events}")
    private String notificationEventsTopic;

    /**
     * Topic for booking-related events (creation, updates, cancellations)
     */
    @Bean
    public NewTopic bookingEventsTopic() {
        return TopicBuilder.name(bookingEventsTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }

    /**
     * Topic for customer-related events (registration, updates)
     */
    @Bean
    public NewTopic customerEventsTopic() {
        return TopicBuilder.name(customerEventsTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }

    /**
     * Topic for notification events (email, SMS)
     */
    @Bean
    public NewTopic notificationEventsTopic() {
        return TopicBuilder.name(notificationEventsTopic)
                .partitions(3)
                .replicas(1)
                .build();
    }
}

