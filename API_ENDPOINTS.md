# API Endpoints Documentation

Complete list of REST API endpoints available in the Hotel Booking Management System.

Base URL: `http://localhost:8080`

## Table of Contents
- [Hotel Management](#hotel-management)
- [Room Management](#room-management)
- [Customer Management](#customer-management)
- [Booking Management](#booking-management)
- [Search (Elasticsearch)](#search-elasticsearch)
- [Health & Monitoring](#health--monitoring)

---

## Hotel Management

### Create Hotel
- **Endpoint**: `POST /api/hotels`
- **Description**: Create a new hotel
- **Request Body**:
```json
{
  "name": "Grand Plaza Hotel",
  "address": "123 Main Street",
  "city": "New York",
  "country": "USA",
  "phoneNumber": "+1-555-0100",
  "email": "info@grandplaza.com",
  "starRating": 5,
  "description": "Luxury hotel in downtown",
  "isActive": true
}
```
- **Response**: `201 Created` with hotel object

### Get Hotel by ID
- **Endpoint**: `GET /api/hotels/{id}`
- **Description**: Retrieve a specific hotel by ID
- **Response**: `200 OK` with hotel object

### Get All Hotels
- **Endpoint**: `GET /api/hotels`
- **Description**: Retrieve all hotels
- **Response**: `200 OK` with list of hotels

### Get Hotels by City
- **Endpoint**: `GET /api/hotels/city/{city}`
- **Description**: Retrieve hotels in a specific city
- **Response**: `200 OK` with list of hotels

### Get Active Hotels
- **Endpoint**: `GET /api/hotels/active`
- **Description**: Retrieve all active hotels
- **Response**: `200 OK` with list of hotels

### Update Hotel
- **Endpoint**: `PUT /api/hotels/{id}`
- **Description**: Update an existing hotel
- **Request Body**: Hotel object (same as create)
- **Response**: `200 OK` with updated hotel

### Delete Hotel
- **Endpoint**: `DELETE /api/hotels/{id}`
- **Description**: Delete a hotel
- **Response**: `204 No Content`

---

## Room Management

### Create Room
- **Endpoint**: `POST /api/rooms/hotel/{hotelId}`
- **Description**: Create a new room for a specific hotel
- **Request Body**:
```json
{
  "roomNumber": "101",
  "roomType": "Deluxe",
  "pricePerNight": 150.00,
  "capacity": 2,
  "description": "Spacious room with city view",
  "hasWifi": true,
  "hasTv": true,
  "hasAirConditioning": true,
  "isAvailable": true
}
```
- **Response**: `201 Created` with room object

### Get Room by ID
- **Endpoint**: `GET /api/rooms/{id}`
- **Description**: Retrieve a specific room by ID
- **Response**: `200 OK` with room object

### Get All Rooms
- **Endpoint**: `GET /api/rooms`
- **Description**: Retrieve all rooms
- **Response**: `200 OK` with list of rooms

### Get Rooms by Hotel
- **Endpoint**: `GET /api/rooms/hotel/{hotelId}`
- **Description**: Retrieve all rooms for a specific hotel
- **Response**: `200 OK` with list of rooms

### Get Available Rooms
- **Endpoint**: `GET /api/rooms/available`
- **Description**: Retrieve all available rooms
- **Response**: `200 OK` with list of rooms

### Get Available Rooms by City
- **Endpoint**: `GET /api/rooms/available/city/{city}`
- **Description**: Retrieve available rooms in a specific city
- **Response**: `200 OK` with list of rooms

### Update Room
- **Endpoint**: `PUT /api/rooms/{id}`
- **Description**: Update an existing room
- **Request Body**: Room object (same as create)
- **Response**: `200 OK` with updated room

### Delete Room
- **Endpoint**: `DELETE /api/rooms/{id}`
- **Description**: Delete a room
- **Response**: `204 No Content`

---

## Customer Management

### Create Customer
- **Endpoint**: `POST /api/customers`
- **Description**: Create a new customer
- **Request Body**:
```json
{
  "firstName": "John",
  "lastName": "Doe",
  "email": "john.doe@example.com",
  "phoneNumber": "+1-555-0123",
  "address": "456 Oak Avenue",
  "city": "Boston",
  "country": "USA",
  "passportNumber": "X12345678",
  "dateOfBirth": "1990-01-15"
}
```
- **Response**: `201 Created` with customer object

### Get Customer by ID
- **Endpoint**: `GET /api/customers/{id}`
- **Description**: Retrieve a specific customer by ID
- **Response**: `200 OK` with customer object

### Get All Customers
- **Endpoint**: `GET /api/customers`
- **Description**: Retrieve all customers
- **Response**: `200 OK` with list of customers

### Get Customer by Email
- **Endpoint**: `GET /api/customers/email/{email}`
- **Description**: Retrieve a customer by email
- **Response**: `200 OK` with customer object

### Update Customer
- **Endpoint**: `PUT /api/customers/{id}`
- **Description**: Update an existing customer
- **Request Body**: Customer object (same as create)
- **Response**: `200 OK` with updated customer

### Delete Customer
- **Endpoint**: `DELETE /api/customers/{id}`
- **Description**: Delete a customer
- **Response**: `204 No Content`

---

## Booking Management

### Create Booking
- **Endpoint**: `POST /api/bookings/room/{roomId}/customer/{customerId}`
- **Description**: Create a new booking
- **Request Body**:
```json
{
  "checkInDate": "2024-06-01",
  "checkOutDate": "2024-06-05",
  "numberOfGuests": 2,
  "specialRequests": "Late check-in requested"
}
```
- **Response**: `201 Created` with booking object (includes auto-calculated totalPrice and bookingReference)

### Get Booking by ID
- **Endpoint**: `GET /api/bookings/{id}`
- **Description**: Retrieve a specific booking by ID
- **Response**: `200 OK` with booking object

### Get Booking by Reference
- **Endpoint**: `GET /api/bookings/reference/{reference}`
- **Description**: Retrieve a booking by booking reference
- **Response**: `200 OK` with booking object

### Get All Bookings
- **Endpoint**: `GET /api/bookings`
- **Description**: Retrieve all bookings
- **Response**: `200 OK` with list of bookings

### Get Bookings by Customer
- **Endpoint**: `GET /api/bookings/customer/{customerId}`
- **Description**: Retrieve all bookings for a customer
- **Response**: `200 OK` with list of bookings

### Get Bookings by Room
- **Endpoint**: `GET /api/bookings/room/{roomId}`
- **Description**: Retrieve all bookings for a room
- **Response**: `200 OK` with list of bookings

### Update Booking Status
- **Endpoint**: `PUT /api/bookings/{id}/status?status={status}`
- **Description**: Update booking status
- **Query Params**: status (PENDING, CONFIRMED, CHECKED_IN, CHECKED_OUT, CANCELLED)
- **Response**: `200 OK` with updated booking

### Cancel Booking
- **Endpoint**: `PUT /api/bookings/{id}/cancel`
- **Description**: Cancel a booking
- **Response**: `200 OK` with cancelled booking

### Check Room Availability
- **Endpoint**: `GET /api/bookings/check-availability?roomId={roomId}&checkIn={date}&checkOut={date}`
- **Description**: Check if a room is available for specific dates
- **Query Params**: 
  - roomId (Long)
  - checkIn (ISO date: YYYY-MM-DD)
  - checkOut (ISO date: YYYY-MM-DD)
- **Response**: `200 OK` with boolean (true if available)

---

## Search (Elasticsearch)

### Search Hotels by Name
- **Endpoint**: `GET /api/search/hotels/name?name={name}`
- **Description**: Search hotels by name (case-insensitive, partial match)
- **Query Params**: name (String)
- **Response**: `200 OK` with list of hotel documents

### Search Hotels by City and Rating
- **Endpoint**: `GET /api/search/hotels/city-rating?city={city}&minRating={rating}`
- **Description**: Search hotels by city and minimum star rating
- **Query Params**: 
  - city (String)
  - minRating (Integer)
- **Response**: `200 OK` with list of hotel documents

### Search Rooms by Price Range
- **Endpoint**: `GET /api/search/rooms/price-range?minPrice={min}&maxPrice={max}`
- **Description**: Search rooms within a price range
- **Query Params**: 
  - minPrice (BigDecimal)
  - maxPrice (BigDecimal)
- **Response**: `200 OK` with list of room documents

### Search Rooms by City and Type
- **Endpoint**: `GET /api/search/rooms/city-type?city={city}&roomType={type}`
- **Description**: Search rooms by city and room type
- **Query Params**: 
  - city (String)
  - roomType (String)
- **Response**: `200 OK` with list of room documents

---

## Health & Monitoring

### Health Check
- **Endpoint**: `GET /actuator/health`
- **Description**: Overall application health including database, Kafka, and Elasticsearch
- **Response**: `200 OK` with health status

### Application Info
- **Endpoint**: `GET /actuator/info`
- **Description**: Application information
- **Response**: `200 OK` with app info

### Metrics
- **Endpoint**: `GET /actuator/metrics`
- **Description**: Application metrics
- **Response**: `200 OK` with metrics list

### Prometheus Metrics
- **Endpoint**: `GET /actuator/prometheus`
- **Description**: Prometheus-formatted metrics
- **Response**: `200 OK` with metrics in Prometheus format

---

## Error Responses

All endpoints may return the following error responses:

### 400 Bad Request
```json
{
  "error": "Validation error message"
}
```

### 404 Not Found
- Empty body with 404 status

### 500 Internal Server Error
```json
{
  "error": "An unexpected error occurred",
  "message": "Detailed error message"
}
```

