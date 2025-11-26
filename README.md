# Hotel Booking Management System

A production-ready Spring Boot 3.x microservice for hotel booking management with comprehensive integrations including PostgreSQL, Apache Kafka, and Elasticsearch.

## 🏨 Business Domain

This microservice manages a hotel booking system with the following entities:
- **Hotels**: Hotel information and management
- **Rooms**: Room details, pricing, and availability
- **Customers**: Customer profiles and information
- **Bookings**: Booking lifecycle management

## 🚀 Features

### REST APIs
- Complete CRUD operations for Hotels, Rooms, Customers, and Bookings
- Advanced search functionality with Elasticsearch
- Room availability checking
- Booking status management and cancellation
- Comprehensive error handling and validation

### Database Integration
- PostgreSQL for persistent data storage
- JPA/Hibernate for ORM
- Entity relationships (One-to-Many, Many-to-One)
- 4 main tables: hotels, rooms, customers, bookings

### Event-Driven Architecture
- Kafka integration for asynchronous event processing
- 3 Kafka topics:
  - `booking-events`: Booking lifecycle events
  - `customer-events`: Customer registration and updates
  - `notification-events`: Email/SMS notification triggers
- Event consumers for real-time processing

### Search Functionality
- Elasticsearch integration for fast search
- Hotel search by name, city, and rating
- Room search by price range, city, and type
- 2 Elasticsearch indices: hotels, rooms

### Health Monitoring
- Spring Boot Actuator integration
- Custom health indicators for Kafka and Elasticsearch
- Comprehensive metrics and monitoring endpoints

## 📋 Prerequisites

- Java 21
- Maven 3.8+
- PostgreSQL 12+
- Apache Kafka 2.8+
- Elasticsearch 8+

## 🛠️ Technology Stack

- **Spring Boot**: 3.5.8
- **Spring Data JPA**: Database access
- **Spring Kafka**: Event streaming
- **Spring Data Elasticsearch**: Search functionality
- **Spring Boot Actuator**: Monitoring and health checks
- **PostgreSQL**: Primary database
- **Lombok**: Code simplification
- **H2**: Testing database

## 📦 Installation & Setup

### 1. Clone the Repository
```bash
git clone <repository-url>
cd TestJavaRepo
```

### 2. Start External Services

#### Using Docker Compose (Recommended)
```bash
# Create docker-compose.yml with services (see INFRASTRUCTURE.md)
docker-compose up -d
```

#### Manual Setup
```bash
# PostgreSQL
createdb hotel_booking_db
psql -c "CREATE USER hotel_user WITH PASSWORD 'hotel_password';"
psql -c "GRANT ALL PRIVILEGES ON DATABASE hotel_booking_db TO hotel_user;"

# Kafka
bin/zookeeper-server-start.sh config/zookeeper.properties
bin/kafka-server-start.sh config/server.properties

# Elasticsearch
bin/elasticsearch
```

### 3. Build the Project
```bash
mvn clean install
```

### 4. Run the Application
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## 📚 API Documentation

See [API_ENDPOINTS.md](API_ENDPOINTS.md) for complete API documentation.

### Quick Start Examples

#### Create a Hotel
```bash
curl -X POST http://localhost:8080/api/hotels \
  -H "Content-Type: application/json" \
  -d '{
    "name": "Grand Plaza Hotel",
    "address": "123 Main Street",
    "city": "New York",
    "country": "USA",
    "phoneNumber": "+1-555-0100",
    "email": "info@grandplaza.com",
    "starRating": 5,
    "description": "Luxury hotel in downtown",
    "isActive": true
  }'
```

#### Create a Room
```bash
curl -X POST http://localhost:8080/api/rooms/hotel/1 \
  -H "Content-Type: application/json" \
  -d '{
    "roomNumber": "101",
    "roomType": "Deluxe",
    "pricePerNight": 150.00,
    "capacity": 2,
    "description": "Spacious room with city view",
    "hasWifi": true,
    "hasTv": true,
    "hasAirConditioning": true,
    "isAvailable": true
  }'
```

#### Create a Customer
```bash
curl -X POST http://localhost:8080/api/customers \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john.doe@example.com",
    "phoneNumber": "+1-555-0123",
    "address": "456 Oak Avenue",
    "city": "Boston",
    "country": "USA"
  }'
```

#### Create a Booking
```bash
curl -X POST http://localhost:8080/api/bookings/room/1/customer/1 \
  -H "Content-Type: application/json" \
  -d '{
    "checkInDate": "2024-06-01",
    "checkOutDate": "2024-06-05",
    "numberOfGuests": 2,
    "specialRequests": "Late check-in requested"
  }'
```

#### Search Hotels
```bash
# Search by name
curl "http://localhost:8080/api/search/hotels/name?name=Grand"

# Search by city and rating
curl "http://localhost:8080/api/search/hotels/city-rating?city=New%20York&minRating=4"
```

## 🏗️ Project Structure

```
src/main/java/com/example/demo/
├── DemoApplication.java          # Main application class
├── config/                       # Configuration classes
│   ├── ElasticsearchConfig.java
│   └── KafkaConfig.java
├── controller/                   # REST controllers
│   ├── BookingController.java
│   ├── CustomerController.java
│   ├── GlobalExceptionHandler.java
│   ├── HotelController.java
│   ├── RoomController.java
│   └── SearchController.java
├── health/                       # Custom health indicators
│   ├── ElasticsearchHealthIndicator.java
│   └── KafkaHealthIndicator.java
├── kafka/                        # Kafka consumers
│   ├── BookingEventConsumer.java
│   ├── CustomerEventConsumer.java
│   └── NotificationEventConsumer.java
├── model/                        # JPA entities and Elasticsearch documents
│   ├── Booking.java
│   ├── Customer.java
│   ├── Hotel.java
│   ├── HotelDocument.java
│   ├── Room.java
│   └── RoomDocument.java
├── repository/                   # Data repositories
│   ├── BookingRepository.java
│   ├── CustomerRepository.java
│   ├── HotelRepository.java
│   ├── HotelSearchRepository.java
│   ├── RoomRepository.java
│   └── RoomSearchRepository.java
└── service/                      # Business logic
    ├── BookingService.java
    ├── CustomerService.java
    ├── HotelService.java
    └── RoomService.java
```

## 📖 Documentation

- **[INFRASTRUCTURE.md](INFRASTRUCTURE.md)**: External dependencies and setup
- **[API_ENDPOINTS.md](API_ENDPOINTS.md)**: Complete REST API documentation
- **[DATABASE_SCHEMA.md](DATABASE_SCHEMA.md)**: Database schema and tables
- **[KAFKA_TOPICS.md](KAFKA_TOPICS.md)**: Kafka topics and event formats

## 🔍 Monitoring & Health Checks

### Health Check Endpoint
```bash
curl http://localhost:8080/actuator/health
```

Response includes:
- Database connectivity
- Kafka cluster status
- Elasticsearch cluster status
- Overall application health

### Metrics
```bash
# All metrics
curl http://localhost:8080/actuator/metrics

# Prometheus format
curl http://localhost:8080/actuator/prometheus
```

## 🧪 Testing

Run tests with:
```bash
mvn test
```

## 🔧 Configuration

All configuration is in `src/main/resources/application.yml`

Key configuration sections:
- **Database**: PostgreSQL connection settings
- **Kafka**: Bootstrap servers and topics
- **Elasticsearch**: Cluster URIs
- **Actuator**: Health check endpoints

## 📊 Key Features for AI Analysis Tools

This microservice is designed to be easily discoverable by AI analysis tools:

✅ **All REST endpoints** clearly defined with proper HTTP methods  
✅ **Database tables** documented with complete schema  
✅ **Kafka topics** listed with event formats  
✅ **Elasticsearch indices** defined with document mappings  
✅ **Health endpoints** for monitoring  
✅ **Comprehensive documentation** in markdown files  

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Commit your changes
4. Push to the branch
5. Create a Pull Request

## 📝 License

This project is for demonstration purposes.

## 👥 Authors

Generated as a Spring Boot microservice example for hotel booking management.

## 🆘 Support

For issues and questions:
- Check the documentation files
- Review API_ENDPOINTS.md for API usage
- Check INFRASTRUCTURE.md for setup issues
- Review application logs for errors

## 🎯 Future Enhancements

- Payment gateway integration
- JWT authentication and authorization
- Rate limiting
- Caching with Redis
- Docker containerization
- Kubernetes deployment manifests
- CI/CD pipeline configuration
- Comprehensive unit and integration tests
- API versioning
- Swagger/OpenAPI documentation

