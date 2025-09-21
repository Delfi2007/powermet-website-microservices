# Prerequisites Installation Guide

## Database Setup

### MySQL Setup
```sql
-- Create databases
CREATE DATABASE powermet_users;
CREATE DATABASE powermet_devices;

-- Create user
CREATE USER 'powermet_user'@'localhost' IDENTIFIED BY 'powermet_pass';
GRANT ALL PRIVILEGES ON powermet_users.* TO 'powermet_user'@'localhost';
GRANT ALL PRIVILEGES ON powermet_devices.* TO 'powermet_user'@'localhost';
FLUSH PRIVILEGES;
```

### MongoDB Setup
```bash
# Install MongoDB and create database
mongosh
use powermet_readings
db.createUser({
  user: "powermet_user",
  pwd: "powermet_pass",
  roles: [ { role: "readWrite", db: "powermet_readings" } ]
})
```

### Redis Setup
```bash
# Install Redis and start service
redis-server

# Test connection
redis-cli ping
```

## Environment Variables

Create a `.env` file in the root directory:

```env
# Database Configuration
DB_URL=jdbc:mysql://localhost:3306/powermet_users
DB_USERNAME=powermet_user
DB_PASSWORD=powermet_pass

MONGODB_URI=mongodb://localhost:27017/powermet_readings

REDIS_HOST=localhost
REDIS_PORT=6379

# Security
JWT_SECRET=powermetSecretKey2024!@#$
EUREKA_PASSWORD=eureka123
CONFIG_PASSWORD=config123

# AI Service
GEMINI_API_KEY=your-gemini-api-key-here

# Kafka (Optional)
KAFKA_SERVERS=localhost:9092
```

## ESP32 Configuration Update

Update your ESP32 code to use the new microservices endpoint:

```cpp
// Update the SERVER_URL in your ESP32 code
#define SERVER_URL "http://localhost:8080/api/v1/data/ingest"

// Add device authentication (optional but recommended)
#define DEVICE_AUTH_KEY "your-device-auth-key"

// In your HTTP POST function, add authentication header
http.addHeader("X-Device-Auth", DEVICE_AUTH_KEY);
```

## Sample User Data

### Consumer User
```json
{
  "username": "john.consumer",
  "email": "john@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Consumer",
  "role": "CONSUMER",
  "meterSerialNumber": "MTR001",
  "address": "123 Main St, City, State"
}
```

### DISCOM Staff User
```json
{
  "username": "admin.discom",
  "email": "admin@discom.com",
  "password": "admin123",
  "firstName": "Admin",
  "lastName": "DISCOM",
  "role": "DISCOM_ADMIN",
  "discomRegion": "NORTH_REGION"
}
```

## API Testing

### Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "john@example.com",
    "password": "password123"
  }'
```

### Send Meter Data (ESP32 simulation)
```bash
curl -X POST http://localhost:8080/api/v1/data/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "deviceId": "ESP32_001",
    "timestamp": 1234567890,
    "voltage": 230.5,
    "current": 5.2,
    "power": 1198.6,
    "energy": 15.75,
    "rssi": -65
  }'
```

### Get Consumer Dashboard
```bash
curl -X GET http://localhost:8080/api/v1/consumer/dashboard/1 \
  -H "Authorization: Bearer YOUR_JWT_TOKEN"
```

## Troubleshooting

### Common Issues

1. **Service Discovery Issues**
   - Check if Eureka server is running on port 8761
   - Verify network connectivity between services

2. **Database Connection Issues**
   - Verify database credentials in configuration
   - Check if databases exist and are accessible

3. **Authentication Issues**
   - Verify JWT secret is consistent across services
   - Check token expiration settings

4. **Port Conflicts**
   - Default ports: 8080 (Gateway), 8081 (User), 8082 (Device), 8083 (Data), 8084 (Analytics), 8761 (Eureka), 8888 (Config)
   - Modify ports in application.yml if conflicts occur

### Health Checks

Monitor service health at:
- http://localhost:8080/actuator/health (Gateway)
- http://localhost:8081/actuator/health (User Service)
- http://localhost:8082/actuator/health (Device Service)
- http://localhost:8083/actuator/health (Data Ingestion)
- http://localhost:8084/actuator/health (Analytics)

### Logs

Check logs in individual service directories for detailed error information.