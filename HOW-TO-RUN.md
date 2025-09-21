# 🚀 How to Run the Smart Meter Website

## Quick Start Guide

### Step 1: Install Prerequisites

#### Install Java 17
```bash
# Download and install Java 17 JDK
# Set JAVA_HOME environment variable
```

#### Install Maven
```bash
# Download Maven 3.6+ and add to PATH
mvn --version  # Verify installation
```

#### Install MySQL
```bash
# Install MySQL 8.0+
# Start MySQL service
```

#### Install MongoDB
```bash
# Install MongoDB Community Edition
# Start MongoDB service
```

#### Install Redis (Optional - for caching)
```bash
# Install Redis and start service
```

### Step 2: Set Up Databases

#### MySQL Setup
```sql
-- Connect to MySQL as root
mysql -u root -p

-- Create databases
CREATE DATABASE powermet_users;
CREATE DATABASE powermet_devices;

-- Create user
CREATE USER 'powermet_user'@'localhost' IDENTIFIED BY 'powermet_pass';
GRANT ALL PRIVILEGES ON powermet_users.* TO 'powermet_user'@'localhost';
GRANT ALL PRIVILEGES ON powermet_devices.* TO 'powermet_user'@'localhost';
FLUSH PRIVILEGES;
```

#### MongoDB Setup
```bash
# MongoDB will auto-create the database when first used
# Database name: powermet_readings
```

### Step 3: Build the Project

```bash
# Navigate to project root
cd d:\powermet-website-microservices

# Build all modules
mvn clean install -DskipTests
```

### Step 4: Start Services (Manual Method)

#### Option A: Manual Service Startup

Open separate terminal windows for each service:

**Terminal 1 - Eureka Server:**
```bash
cd eureka-server
mvn spring-boot:run
```
Wait for startup (usually ~30 seconds), then continue...

**Terminal 2 - Config Server:**
```bash
cd config-server
mvn spring-boot:run
```

**Terminal 3 - User Service:**
```bash
cd user-service
mvn spring-boot:run
```

**Terminal 4 - Device Service:**
```bash
cd device-service
mvn spring-boot:run
```

**Terminal 5 - Data Ingestion Service:**
```bash
cd data-ingestion-service
mvn spring-boot:run
```

**Terminal 6 - Analytics Service:**
```bash
cd analytics-service
mvn spring-boot:run
```

**Terminal 7 - API Gateway:**
```bash
cd api-gateway
mvn spring-boot:run
```

#### Option B: Automated Startup (Windows)
```bash
# Run the batch script
start-services.bat
```

### Step 5: Verify Installation

#### Check Service Registry
- Open browser: http://localhost:8761
- Verify all services are registered

#### Check API Gateway
- Open browser: http://localhost:8080/actuator/health
- Should return: `{"status":"UP"}`

### Step 6: Test the System

#### Create Test User (Consumer)
```bash
curl -X POST http://localhost:8080/api/v1/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "testuser",
    "email": "test@example.com", 
    "password": "password123",
    "firstName": "Test",
    "lastName": "User",
    "role": "CONSUMER",
    "meterSerialNumber": "MTR001"
  }'
```

#### Login
```bash
curl -X POST http://localhost:8080/api/v1/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "test@example.com",
    "password": "password123"
  }'
```

#### Test ESP32 Data Ingestion
```bash
curl -X POST http://localhost:8080/api/v1/data/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "deviceId": "ESP32_001",
    "timestamp": 1694775600000,
    "voltage": 230.5,
    "current": 5.2,
    "power": 1198.6,
    "energy": 15.75,
    "rssi": -65
  }'
```

### Step 7: Access Dashboards

#### For Consumers:
- URL: http://localhost:8080/api/v1/consumer/dashboard/1
- Login with consumer credentials

#### For DISCOM Staff:
- URL: http://localhost:8080/api/v1/discom/dashboard/NORTH_REGION  
- Login with DISCOM credentials

### ESP32 Configuration Update

Update your ESP32 code with the new endpoint:

```cpp
// In your ESP32 code, change this line:
#define SERVER_URL "http://localhost:8080/api/v1/data/ingest"

// Or if accessing from external network:
#define SERVER_URL "http://YOUR_SERVER_IP:8080/api/v1/data/ingest"
```

### Service Ports

| Service | Port | URL |
|---------|------|-----|
| Eureka Server | 8761 | http://localhost:8761 |
| Config Server | 8888 | http://localhost:8888 |
| API Gateway | 8080 | http://localhost:8080 |
| User Service | 8081 | http://localhost:8081 |
| Device Service | 8082 | http://localhost:8082 |
| Data Ingestion | 8083 | http://localhost:8083 |
| Analytics Service | 8084 | http://localhost:8084 |

### Troubleshooting

#### Common Issues:

1. **Port already in use:**
   ```bash
   # Kill process using the port
   netstat -ano | findstr :8080
   taskkill /PID <PID> /F
   ```

2. **Java not found:**
   ```bash
   # Set JAVA_HOME environment variable
   set JAVA_HOME=C:\Program Files\Java\jdk-17
   ```

3. **Maven not found:**
   ```bash
   # Add Maven to PATH
   set PATH=%PATH%;C:\apache-maven-3.8.6\bin
   ```

4. **Database connection failed:**
   - Check if MySQL/MongoDB services are running
   - Verify credentials in configuration files

5. **Services not registering with Eureka:**
   - Ensure Eureka server started first
   - Check network connectivity
   - Verify eureka server URL in configs

### Health Monitoring

Monitor service health:
- Gateway: http://localhost:8080/actuator/health
- User Service: http://localhost:8081/actuator/health  
- Device Service: http://localhost:8082/actuator/health
- Data Ingestion: http://localhost:8083/actuator/health
- Analytics: http://localhost:8084/actuator/health

### Next Steps

1. Configure SSL/TLS for production
2. Set up external configuration server
3. Implement monitoring and logging
4. Deploy to cloud infrastructure
5. Configure domain names and load balancers

## 🎉 Your Smart Meter Website is Ready!

The system provides:
- ✅ Secure JWT authentication
- ✅ Role-based access (Consumer/DISCOM)
- ✅ Real-time data ingestion from ESP32
- ✅ Hierarchical device management
- ✅ Tamper detection and alerts
- ✅ Consumer and DISCOM dashboards
- ✅ Energy analytics and forecasting
- ✅ Scalable microservices architecture