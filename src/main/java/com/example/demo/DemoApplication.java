package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.kafka.annotation.EnableKafka;

/**
 * Main Spring Boot Application for Hotel Booking Management System.
 * This microservice provides REST APIs for managing hotels, rooms, bookings, and customers.
 * It integrates with PostgreSQL, Kafka, and Elasticsearch.
 */
@SpringBootApplication
@EnableKafka
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

}
