# Smart Meter Microservices Platform

A comprehensive microservices-based smart meter data management system built with Spring Boot, designed for reliability, scalability, and data security.

## 🚀 Quick Start

### 1. Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8.0+
- MongoDB (optional)

### 2. Database Setup
```sql
-- MySQL Setup
CREATE DATABASE powermet_users;
CREATE DATABASE powermet_devices;
CREATE USER 'powermet_user'@'localhost' IDENTIFIED BY 'powermet_pass';
GRANT ALL PRIVILEGES ON powermet_users.* TO 'powermet_user'@'localhost';
GRANT ALL PRIVILEGES ON powermet_devices.* TO 'powermet_user'@'localhost';
FLUSH PRIVILEGES;
```

### 3. Build & Run
```bash
# Option 1: Automated (Windows)
build-and-run.bat

# Option 2: Manual
mvn clean install -DskipTests

# Start services in order:
cd eureka-server && mvn spring-boot:run      # Port 8761
cd user-service && mvn spring-boot:run       # Port 8081  
cd data-ingestion-service && mvn spring-boot:run # Port 8083
cd api-gateway && mvn spring-boot:run        # Port 8080
```

### 4. Verify Setup
- Eureka Dashboard: http://localhost:8761
- API Gateway Health: http://localhost:8080/actuator/health
- Test Data Ingestion: 
  ```bash
  curl -X POST http://localhost:8080/api/v1/data/ingest \
    -H "Content-Type: application/json" \
    -d '{"deviceId":"ESP32_001","timestamp":1694775600000,"voltage":230.5,"current":5.2,"power":1198.6,"energy":15.75,"rssi":-65}'
  ```

### 5. Update ESP32 Code
```cpp
// Change this line in your ESP32 code:
#define SERVER_URL "http://YOUR_COMPUTER_IP:8080/api/v1/data/ingest"
```

## Architecture Overview

This project implements a microservices architecture with the following services:

- **Eureka Server** (Port 8761) - Service Discovery
- **Config Server** (Port 8888) - Centralized Configuration
- **API Gateway** (Port 8080) - Single Entry Point
- **User Service** (Port 8081) - Authentication & User Management
- **Device Service** (Port 8082) - Smart Meter Device Management
- **Data Ingestion Service** (Port 8083) - Secure Data Collection
- **Analytics Service** (Port 8084) - Data Processing & Analytics
- **Notification Service** (Port 8085) - Alerts & Notifications

## Key Features

### Security & Data Integrity
- JWT-based authentication with role-based access control
- Data encryption in transit and at rest
- Tamper detection and data validation
- Secure API endpoints with rate limiting

### Device Management
- Unique device identity matching manual meters
- Hierarchical device organization
- Real-time device status monitoring
- Tamper detection and alerting

### Multi-Tenant Dashboard
- **Consumer Dashboard**: Personal energy usage monitoring
- **DISCOM Dashboard**: Grid management and analytics
- Role-based UI components and data access

### Reliability & Failsafe
- Circuit breaker patterns
- Retry mechanisms with exponential backoff
- Data backup and recovery
- Health monitoring and alerting

### Scalability
- Horizontal scaling support
- Load balancing
- Asynchronous processing
- Caching strategies

## Technology Stack

- **Backend**: Spring Boot 3.1.5, Spring Cloud 2022.0.4
- **Database**: MongoDB (readings), MySQL (user/device data), Redis (caching)
- **Security**: Spring Security, JWT
- **Service Discovery**: Netflix Eureka
- **API Gateway**: Spring Cloud Gateway
- **Configuration**: Spring Cloud Config
- **Monitoring**: Spring Boot Actuator, Micrometer
- **Build Tool**: Maven

## Quick Start

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher
- MongoDB
- MySQL
- Redis

### Running the Services

1. Start infrastructure services:
```bash
# Start Eureka Server
cd eureka-server
mvn spring-boot:run

# Start Config Server
cd config-server
mvn spring-boot:run
```

2. Start application services:
```bash
# Start all services in order
cd user-service && mvn spring-boot:run &
cd device-service && mvn spring-boot:run &
cd data-ingestion-service && mvn spring-boot:run &
cd analytics-service && mvn spring-boot:run &
cd notification-service && mvn spring-boot:run &
cd api-gateway && mvn spring-boot:run &
```

### Access Points

- **Eureka Dashboard**: http://localhost:8761
- **API Gateway**: http://localhost:8080
- **Consumer Dashboard**: http://localhost:8080/consumer
- **DISCOM Dashboard**: http://localhost:8080/discom

## ESP32 Configuration

Update your ESP32 code to send data to the new microservices endpoint:

```cpp
#define SERVER_URL "http://localhost:8080/api/v1/data/ingest"
```

## API Documentation

### Authentication Endpoints
- `POST /api/v1/auth/login` - User login
- `POST /api/v1/auth/refresh` - Token refresh
- `POST /api/v1/auth/logout` - User logout

### Data Ingestion Endpoints
- `POST /api/v1/data/ingest` - ESP32 data ingestion
- `GET /api/v1/data/readings/{deviceId}` - Get device readings

### Device Management Endpoints
- `GET /api/v1/devices` - List all devices
- `POST /api/v1/devices` - Register new device
- `GET /api/v1/devices/{deviceId}` - Get device details
- `PUT /api/v1/devices/{deviceId}` - Update device
- `DELETE /api/v1/devices/{deviceId}` - Remove device

### Analytics Endpoints
- `GET /api/v1/analytics/summary` - Analytics summary
- `GET /api/v1/analytics/anomalies` - Anomaly detection
- `GET /api/v1/analytics/forecast` - Power consumption forecast

## Security Configuration

### User Roles
- **CONSUMER**: Access to personal energy data
- **DISCOM_OPERATOR**: Access to grid monitoring
- **DISCOM_ADMIN**: Full administrative access

### Authentication Flow
1. User logs in with credentials
2. System validates and returns JWT token
3. Client includes token in Authorization header
4. Gateway validates token and routes request
5. Services authorize based on user role

## Monitoring & Health Checks

Each service exposes health endpoints:
- `/actuator/health` - Service health status
- `/actuator/metrics` - Service metrics
- `/actuator/info` - Service information

## Development Guidelines

### Adding New Services
1. Create new module in root `pom.xml`
2. Implement service with appropriate dependencies
3. Register with Eureka for service discovery
4. Add routing rules in API Gateway
5. Update documentation

### Data Models
- Use DTOs for API contracts
- Implement proper validation
- Follow naming conventions
- Add audit fields (createdAt, updatedAt, version)

### Error Handling
- Use global exception handlers
- Return consistent error responses
- Log errors with correlation IDs
- Implement circuit breakers

## Contributing

1. Fork the repository
2. Create feature branch
3. Implement changes with tests
4. Submit pull request

## License

This project is licensed under the MIT License.