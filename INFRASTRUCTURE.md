# Infrastructure Dependencies

This document lists all external dependencies required by the Hotel Booking Management System microservice.

## Required External Services

### 1. PostgreSQL Database
- **Version**: 12.x or higher
- **Purpose**: Primary relational database for storing hotel, room, customer, and booking data
- **Connection Details**:
  - Host: `localhost`
  - Port: `5432`
  - Database Name: `hotel_booking_db`
  - Username: `hotel_user`
  - Password: `hotel_password`
- **Tables**: hotels, rooms, customers, bookings
- **Configuration**: See `application.yml` under `spring.datasource`

### 2. Apache Kafka
- **Version**: 2.8.x or higher
- **Purpose**: Event streaming platform for asynchronous messaging
- **Connection Details**:
  - Bootstrap Servers: `localhost:9092`
  - Consumer Group ID: `hotel-booking-consumer-group`
- **Topics**:
  - `booking-events`: Booking lifecycle events
  - `customer-events`: Customer registration and updates
  - `notification-events`: Email/SMS notifications
- **Configuration**: See `application.yml` under `spring.kafka`

### 3. Elasticsearch
- **Version**: 8.x or higher
- **Purpose**: Search engine for hotel and room search functionality
- **Connection Details**:
  - URI: `http://localhost:9200`
- **Indices**:
  - `hotels`: Hotel search documents
  - `rooms`: Room search documents
- **Configuration**: See `application.yml` under `spring.elasticsearch`

## Setup Instructions

### PostgreSQL Setup
```bash
# Create database
createdb hotel_booking_db

# Create user
psql -c "CREATE USER hotel_user WITH PASSWORD 'hotel_password';"

# Grant privileges
psql -c "GRANT ALL PRIVILEGES ON DATABASE hotel_booking_db TO hotel_user;"
```

### Kafka Setup
```bash
# Start Zookeeper
bin/zookeeper-server-start.sh config/zookeeper.properties

# Start Kafka
bin/kafka-server-start.sh config/server.properties

# Topics are auto-created by the application
```

### Elasticsearch Setup
```bash
# Start Elasticsearch
bin/elasticsearch

# Indices are auto-created by Spring Data Elasticsearch
```

## Docker Compose (Alternative)

For local development, you can use Docker Compose to start all services:

```yaml
version: '3.8'
services:
  postgres:
    image: postgres:14
    environment:
      POSTGRES_DB: hotel_booking_db
      POSTGRES_USER: hotel_user
      POSTGRES_PASSWORD: hotel_password
    ports:
      - "5432:5432"

  kafka:
    image: confluentinc/cp-kafka:latest
    environment:
      KAFKA_ZOOKEEPER_CONNECT: zookeeper:2181
      KAFKA_ADVERTISED_LISTENERS: PLAINTEXT://localhost:9092
    ports:
      - "9092:9092"
    depends_on:
      - zookeeper

  zookeeper:
    image: confluentinc/cp-zookeeper:latest
    environment:
      ZOOKEEPER_CLIENT_PORT: 2181
    ports:
      - "2181:2181"

  elasticsearch:
    image: docker.elastic.co/elasticsearch/elasticsearch:8.11.0
    environment:
      - discovery.type=single-node
      - xpack.security.enabled=false
    ports:
      - "9200:9200"
```

## Health Checks

The application provides health check endpoints to verify connectivity:

- **Overall Health**: `GET /actuator/health`
- **Database Health**: Included in overall health
- **Kafka Health**: Custom indicator in overall health
- **Elasticsearch Health**: Custom indicator in overall health

## Monitoring

Additional actuator endpoints:
- **Metrics**: `GET /actuator/metrics`
- **Info**: `GET /actuator/info`
- **Prometheus**: `GET /actuator/prometheus` (if Prometheus is configured)

