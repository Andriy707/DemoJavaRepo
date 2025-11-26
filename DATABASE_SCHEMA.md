# Database Schema Documentation

This document describes the database schema for the Hotel Booking Management System.

**Database Name**: `hotel_booking_db`  
**Database Type**: PostgreSQL  
**ORM**: Hibernate/JPA

---

## Tables Overview

1. `hotels` - Hotel information
2. `rooms` - Room details with relationship to hotels
3. `customers` - Customer information
4. `bookings` - Booking records with relationships to rooms and customers

---

## Table: `hotels`

Stores information about hotels in the system.

### Columns

| Column Name    | Data Type     | Constraints                | Description                    |
|----------------|---------------|----------------------------|--------------------------------|
| id             | BIGINT        | PRIMARY KEY, AUTO_INCREMENT| Unique hotel identifier        |
| name           | VARCHAR(255)  | NOT NULL                   | Hotel name                     |
| address        | VARCHAR(255)  | NOT NULL                   | Street address                 |
| city           | VARCHAR(255)  | NOT NULL                   | City name                      |
| country        | VARCHAR(255)  | NOT NULL                   | Country name                   |
| phone_number   | VARCHAR(255)  |                            | Contact phone number           |
| email          | VARCHAR(255)  |                            | Contact email address          |
| star_rating    | INTEGER       | NOT NULL                   | Star rating (1-5)              |
| description    | VARCHAR(1000) |                            | Hotel description              |
| is_active      | BOOLEAN       | DEFAULT TRUE               | Whether hotel is active        |

### Relationships
- **One-to-Many** with `rooms`: One hotel has many rooms

### Indexes
- Primary key on `id`
- Index on `city` (for city-based queries)
- Index on `star_rating` (for rating-based queries)

---

## Table: `rooms`

Stores information about rooms in hotels.

### Columns

| Column Name          | Data Type      | Constraints                | Description                    |
|----------------------|----------------|----------------------------|--------------------------------|
| id                   | BIGINT         | PRIMARY KEY, AUTO_INCREMENT| Unique room identifier         |
| room_number          | VARCHAR(255)   | NOT NULL                   | Room number                    |
| room_type            | VARCHAR(255)   | NOT NULL                   | Type (Single, Double, Suite)   |
| price_per_night      | DECIMAL(19,2)  | NOT NULL                   | Price per night                |
| capacity             | INTEGER        | NOT NULL                   | Number of guests               |
| description          | VARCHAR(1000)  |                            | Room description               |
| has_wifi             | BOOLEAN        | DEFAULT TRUE               | Has WiFi                       |
| has_tv               | BOOLEAN        | DEFAULT TRUE               | Has TV                         |
| has_air_conditioning | BOOLEAN        | DEFAULT TRUE               | Has air conditioning           |
| is_available         | BOOLEAN        | DEFAULT TRUE               | Room availability status       |
| hotel_id             | BIGINT         | FOREIGN KEY, NOT NULL      | Reference to hotels table      |

### Relationships
- **Many-to-One** with `hotels`: Many rooms belong to one hotel
- **One-to-Many** with `bookings`: One room has many bookings

### Foreign Keys
- `hotel_id` references `hotels(id)` ON DELETE CASCADE

### Indexes
- Primary key on `id`
- Foreign key index on `hotel_id`
- Index on `room_type` (for type-based queries)
- Index on `is_available` (for availability queries)

---

## Table: `customers`

Stores customer information.

### Columns

| Column Name     | Data Type     | Constraints                | Description                    |
|-----------------|---------------|----------------------------|--------------------------------|
| id              | BIGINT        | PRIMARY KEY, AUTO_INCREMENT| Unique customer identifier     |
| first_name      | VARCHAR(255)  | NOT NULL                   | Customer first name            |
| last_name       | VARCHAR(255)  | NOT NULL                   | Customer last name             |
| email           | VARCHAR(255)  | NOT NULL, UNIQUE           | Email address                  |
| phone_number    | VARCHAR(255)  | NOT NULL                   | Phone number                   |
| address         | VARCHAR(255)  |                            | Street address                 |
| city            | VARCHAR(255)  |                            | City name                      |
| country         | VARCHAR(255)  |                            | Country name                   |
| passport_number | VARCHAR(255)  |                            | Passport number                |
| date_of_birth   | VARCHAR(255)  |                            | Date of birth                  |
| created_at      | TIMESTAMP     |                            | Record creation timestamp      |
| updated_at      | TIMESTAMP     |                            | Record update timestamp        |

### Relationships
- **One-to-Many** with `bookings`: One customer has many bookings

### Unique Constraints
- `email` must be unique

### Indexes
- Primary key on `id`
- Unique index on `email`

---

## Table: `bookings`

Stores booking information.

### Columns

| Column Name       | Data Type     | Constraints                | Description                    |
|-------------------|---------------|----------------------------|--------------------------------|
| id                | BIGINT        | PRIMARY KEY, AUTO_INCREMENT| Unique booking identifier      |
| check_in_date     | DATE          | NOT NULL                   | Check-in date                  |
| check_out_date    | DATE          | NOT NULL                   | Check-out date                 |
| total_price       | DECIMAL(19,2) | NOT NULL                   | Total booking price            |
| number_of_guests  | INTEGER       | NOT NULL                   | Number of guests               |
| booking_status    | VARCHAR(255)  | NOT NULL                   | Status (PENDING, CONFIRMED, etc.)|
| special_requests  | VARCHAR(1000) |                            | Special requests               |
| booking_reference | VARCHAR(255)  | UNIQUE                     | Unique booking reference       |
| created_at        | TIMESTAMP     |                            | Booking creation timestamp     |
| updated_at        | TIMESTAMP     |                            | Booking update timestamp       |
| room_id           | BIGINT        | FOREIGN KEY, NOT NULL      | Reference to rooms table       |
| customer_id       | BIGINT        | FOREIGN KEY, NOT NULL      | Reference to customers table   |

### Relationships
- **Many-to-One** with `rooms`: Many bookings for one room
- **Many-to-One** with `customers`: Many bookings for one customer

### Foreign Keys
- `room_id` references `rooms(id)` ON DELETE RESTRICT
- `customer_id` references `customers(id)` ON DELETE RESTRICT

### Unique Constraints
- `booking_reference` must be unique

### Indexes
- Primary key on `id`
- Unique index on `booking_reference`
- Foreign key index on `room_id`
- Foreign key index on `customer_id`
- Index on `booking_status` (for status-based queries)

### Enum Values for `booking_status`
- `PENDING`: Booking is pending confirmation
- `CONFIRMED`: Booking is confirmed
- `CHECKED_IN`: Customer has checked in
- `CHECKED_OUT`: Customer has checked out
- `CANCELLED`: Booking has been cancelled

---

## Entity Relationships Diagram (ERD)

```
hotels (1) ----< (N) rooms (1) ----< (N) bookings (N) >---- (1) customers

hotels:
  - id (PK)
  - name
  - address
  - city
  - country
  - ...

rooms:
  - id (PK)
  - hotel_id (FK -> hotels.id)
  - room_number
  - room_type
  - price_per_night
  - ...

bookings:
  - id (PK)
  - room_id (FK -> rooms.id)
  - customer_id (FK -> customers.id)
  - check_in_date
  - check_out_date
  - booking_status
  - ...

customers:
  - id (PK)
  - first_name
  - last_name
  - email (UNIQUE)
  - ...
```

---

## Database Configuration

### JPA Settings
- **DDL Auto**: `update` (automatically updates schema)
- **Show SQL**: `true` (logs SQL statements)
- **Dialect**: `org.hibernate.dialect.PostgreSQLDialect`

### Connection Pool
Uses HikariCP (default Spring Boot connection pool)

### Sample Connection String
```
jdbc:postgresql://localhost:5432/hotel_booking_db
```

---

## Notes

1. All tables use `BIGINT` for primary keys to support large-scale data
2. Timestamps (`created_at`, `updated_at`) are automatically managed by JPA lifecycle callbacks
3. The `booking_reference` is auto-generated using timestamp pattern: `BK{timestamp}`
4. Cascading deletes are configured at the JPA level for `hotels -> rooms` relationship
5. Foreign key constraints prevent deletion of rooms or customers that have active bookings

