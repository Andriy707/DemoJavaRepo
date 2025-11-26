# Kafka Topics Documentation

This document describes all Kafka topics used in the Hotel Booking Management System.

**Kafka Cluster**: `localhost:9092`  
**Consumer Group ID**: `hotel-booking-consumer-group`

---

## Topics Overview

| Topic Name           | Partitions | Replicas | Purpose                                    |
|----------------------|------------|----------|--------------------------------------------|
| booking-events       | 3          | 1        | Booking lifecycle events                   |
| customer-events      | 3          | 1        | Customer registration and updates          |
| notification-events  | 3          | 1        | Email/SMS notification triggers            |

---

## Topic: `booking-events`

### Purpose
Handles all events related to the booking lifecycle including creation, updates, status changes, and cancellations.

### Partition Strategy
- 3 partitions for parallel processing
- Key: Booking Reference or Customer ID (for ordering)

### Message Format
Plain text messages with structured format: `EVENT_TYPE: key=value, key=value, ...`

### Event Types

#### 1. BOOKING_CREATED
**When**: A new booking is successfully created
**Producer**: `BookingService.createBooking()`
**Message Format**:
```
BOOKING_CREATED: Reference=BK1234567890, Room=101, Customer=John Doe, CheckIn=2024-06-01, CheckOut=2024-06-05
```

#### 2. BOOKING_STATUS_CHANGED
**When**: Booking status is updated (e.g., from CONFIRMED to CHECKED_IN)
**Producer**: `BookingService.updateBookingStatus()`
**Message Format**:
```
BOOKING_STATUS_CHANGED: Reference=BK1234567890, OldStatus=CONFIRMED, NewStatus=CHECKED_IN
```

#### 3. BOOKING_CANCELLED
**When**: A booking is cancelled
**Producer**: `BookingService.cancelBooking()`
**Message Format**:
```
BOOKING_CANCELLED: Reference=BK1234567890, Customer=john.doe@example.com
```

### Consumers
- **BookingEventConsumer**: Processes booking events for analytics, room availability updates, and business logic

### Use Cases
- Update room availability in real-time
- Trigger refund processes for cancellations
- Update analytics and reporting systems
- Maintain audit trail of booking changes

---

## Topic: `customer-events`

### Purpose
Handles events related to customer lifecycle including registration, profile updates, and other customer-related activities.

### Partition Strategy
- 3 partitions for parallel processing
- Key: Customer ID or Email (for ordering)

### Message Format
Plain text messages with structured format: `EVENT_TYPE: key=value, key=value, ...`

### Event Types

#### 1. CUSTOMER_CREATED
**When**: A new customer registers in the system
**Producer**: `CustomerService.createCustomer()`
**Message Format**:
```
CUSTOMER_CREATED: ID=123, Email=john.doe@example.com
```

#### 2. CUSTOMER_UPDATED
**When**: Customer profile information is updated
**Producer**: `CustomerService.updateCustomer()`
**Message Format**:
```
CUSTOMER_UPDATED: ID=123, Email=john.doe@example.com
```

### Consumers
- **CustomerEventConsumer**: Processes customer events for CRM integration, loyalty programs, and welcome emails

### Use Cases
- Send welcome emails to new customers
- Sync customer data with external CRM systems
- Create loyalty program accounts
- Update customer preferences across systems
- Maintain customer audit trail

---

## Topic: `notification-events`

### Purpose
Handles notification triggers for sending emails, SMS, and other communication to customers.

### Partition Strategy
- 3 partitions for parallel processing
- Key: Customer Email or Phone Number

### Message Format
Plain text messages with structured format: `EVENT_TYPE: key=value, key=value, ...`

### Event Types

#### 1. BOOKING_CONFIRMATION_EMAIL
**When**: A booking is successfully created and confirmed
**Producer**: `BookingService.createBooking()`
**Message Format**:
```
BOOKING_CONFIRMATION_EMAIL: To=john.doe@example.com, BookingRef=BK1234567890
```

#### 2. BOOKING_CANCELLATION_EMAIL
**When**: A booking is cancelled
**Producer**: `BookingService.cancelBooking()`
**Message Format**:
```
BOOKING_CANCELLATION_EMAIL: To=john.doe@example.com, BookingRef=BK1234567890
```

### Consumers
- **NotificationEventConsumer**: Processes notification events and sends emails/SMS via external services

### Use Cases
- Send booking confirmation emails
- Send booking cancellation notifications
- Send check-in reminders
- Send payment receipts
- Send promotional offers

### Integration Points
- Email Service (SMTP or third-party like SendGrid, AWS SES)
- SMS Service (Twilio, AWS SNS)
- Push Notification Services

---

## Kafka Configuration

### Producer Configuration
```yaml
spring:
  kafka:
    producer:
      key-serializer: org.apache.kafka.common.serialization.StringSerializer
      value-serializer: org.apache.kafka.common.serialization.StringSerializer
```

### Consumer Configuration
```yaml
spring:
  kafka:
    consumer:
      group-id: hotel-booking-consumer-group
      auto-offset-reset: earliest
      key-deserializer: org.apache.kafka.common.serialization.StringDeserializer
      value-deserializer: org.apache.kafka.common.serialization.StringDeserializer
```

---

## Topic Management

### Auto-Creation
Topics are automatically created by the `KafkaConfig` class using Spring Kafka's `NewTopic` beans.

### Manual Topic Creation
If you need to create topics manually:

```bash
# Create booking-events topic
kafka-topics.sh --create --topic booking-events --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1

# Create customer-events topic
kafka-topics.sh --create --topic customer-events --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1

# Create notification-events topic
kafka-topics.sh --create --topic notification-events --bootstrap-server localhost:9092 --partitions 3 --replication-factor 1
```

### Topic Listing
```bash
kafka-topics.sh --list --bootstrap-server localhost:9092
```

### Topic Consumption (for testing)
```bash
# Console consumer for booking-events
kafka-console-consumer.sh --topic booking-events --bootstrap-server localhost:9092 --from-beginning

# Console consumer for customer-events
kafka-console-consumer.sh --topic customer-events --bootstrap-server localhost:9092 --from-beginning

# Console consumer for notification-events
kafka-console-consumer.sh --topic notification-events --bootstrap-server localhost:9092 --from-beginning
```

---

## Error Handling

### Retry Strategy
- Failed messages are logged and can be reprocessed
- Consider implementing Dead Letter Queue (DLQ) for production

### Monitoring
- Monitor consumer lag using Kafka monitoring tools
- Track message processing rates and errors

---

## Future Enhancements

Potential additional topics for future features:
- `payment-events`: Payment processing events
- `hotel-events`: Hotel creation and updates
- `room-events`: Room availability changes
- `analytics-events`: Business analytics data
- `audit-events`: System audit trail

