# Reactive Microservices Client Management System

This project demonstrates the migration from a monolithic Spring Boot application to a reactive microservices architecture following hexagonal architecture principles.

## Architecture Overview

### Architecture Patterns
- **Hexagonal Architecture** (Ports and Adapters)
- **Reactive Microservices** with Spring WebFlux
- **CQRS + Event Sourcing** for data consistency
- **Saga Pattern** for distributed transactions

### Technology Stack
- **Framework**: Spring Boot 3.x
- **Reactive Stack**: Spring WebFlux + Project Reactor
- **Databases**: PostgreSQL with R2DBC, Redis Reactive, InfluxDB
- **Messaging**: Apache Kafka, RabbitMQ
- **API Gateway**: Spring Cloud Gateway
- **Service Discovery**: Netflix Eureka
- **Monitoring**: Micrometer, Prometheus, Grafana
- **Tracing**: Spring Cloud Sleuth + Zipkin

## Microservices

1. **user-service** (Port: 8081) - User management and authentication
2. **motel-service** (Port: 8082) - Motel and room management
3. **reservation-service** (Port: 8083) - Reservation management
4. **payment-service** (Port: 8084) - Payment processing
5. **notification-service** (Port: 8085) - Notifications and messaging
6. **analytics-service** (Port: 8086) - Analytics and metrics

## Infrastructure Services

- **Service Discovery** (Port: 8761) - Netflix Eureka
- **API Gateway** (Port: 8080) - Spring Cloud Gateway
- **PostgreSQL** (Port: 5432) - Primary database
- **Redis** (Port: 6379) - Caching and session storage
- **Kafka** (Port: 9092) - Event streaming
- **InfluxDB** (Port: 8086) - Time series data
- **Prometheus** (Port: 9090) - Metrics collection
- **Grafana** (Port: 3000) - Monitoring dashboards
- **Zipkin** (Port: 9411) - Distributed tracing

## Quick Start

### Prerequisites
- Java 21
- Maven 3.8+
- Docker & Docker Compose

### 1. Start Infrastructure
```bash
chmod +x scripts/start-infrastructure.sh
./scripts/start-infrastructure.sh
```

### 2. Build All Services
```bash
chmod +x scripts/build-all.sh
./scripts/build-all.sh
```

### 3. Start Services
```bash
chmod +x scripts/start-services.sh
./scripts/start-services.sh
```

### 4. Docker Deployment (Alternative)
```bash
cd infrastructure
docker-compose up -d
```

## Service Architecture

Each microservice follows the hexagonal architecture pattern:

```
src/main/java/com/{service-name}/
├── domain/
│   ├── model/          # Domain entities
│   ├── service/        # Domain services
│   ├── port/
│   │   ├── in/         # Inbound ports (use cases)
│   │   └── out/        # Outbound ports (repositories, events)
│   └── event/          # Domain events
├── application/
│   ├── usecase/        # Use case implementation
│   ├── handler/        # Command/query handlers
│   └── config/         # Application configuration
└── infrastructure/
    ├── adapter/
    │   ├── in/
    │   │   ├── web/        # REST controllers
    │   │   └── messaging/  # Message consumers
    │   └── out/
    │       ├── persistence/ # DB adapters
    │       ├── messaging/   # Message producers
    │       └── external/    # External clients
    └── config/         # Infrastructure configuration
```

## Event-Driven Communication

The system uses Kafka for asynchronous communication between services:

- **User Events**: User creation, updates, status changes
- **Reservation Events**: Bookings, cancellations, check-ins/outs
- **Payment Events**: Payment processing, confirmations, failures
- **Notification Events**: Email, SMS, push notifications

## Monitoring & Observability

- **Prometheus**: Metrics collection from all services
- **Grafana**: Custom dashboards for business and technical metrics
- **Zipkin**: Distributed tracing across microservices
- **Spring Boot Actuator**: Health checks and application metrics

## API Documentation

Each service exposes REST endpoints:

- **API Gateway**: `http://localhost:8080/api/{service}/**`
- **Direct Service Access**: `http://localhost:808x/**`

## Database Schema

Each service has its own database:
- `userdb` - User profiles and authentication
- `moteldb` - Motel and room information
- `reservationdb` - Booking and reservation data
- `paymentdb` - Payment transactions and history

## Security

- JWT-based authentication through API Gateway
- OAuth2 Resource Server configuration
- Inter-service communication security
- Role-based access control (RBAC)

## Development Guidelines

### Adding New Features
1. Define domain model in `domain/model`
2. Create use case interfaces in `domain/port/in`
3. Implement use cases in `application/usecase`
4. Add infrastructure adapters in `infrastructure/adapter`
5. Create domain events if needed
6. Add integration tests

### Testing Strategy
- Unit tests for domain logic
- Integration tests for adapters
- Contract tests for API endpoints
- End-to-end tests for complete workflows

## Migration Strategy

This architecture provides a clear migration path from the monolithic system:

1. **Phase 1**: Extract user management (user-service)
2. **Phase 2**: Extract motel management (motel-service)
3. **Phase 3**: Extract reservations (reservation-service)
4. **Phase 4**: Extract payments (payment-service)
5. **Phase 5**: Add notifications (notification-service)
6. **Phase 6**: Add analytics (analytics-service)

Each phase can be deployed independently while maintaining backward compatibility with the existing monolith.