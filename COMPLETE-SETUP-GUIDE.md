# 🚀 Complete Setup Guide for Smart Meter Website

## ⚡ Quick Start (Automated Setup)

### Prerequisites Check
Before starting, ensure you have:
- ✅ Java 17+ installed
- ✅ MySQL 8.0+ installed and running
- ✅ MongoDB installed and running (optional but recommended)

### Step 1: Install Maven (if not installed)

#### Windows:
1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract to `C:\apache-maven-3.9.5`
3. Add to PATH: `C:\apache-maven-3.9.5\bin`
4. Test: Open new cmd/PowerShell → `mvn --version`

#### Alternative - Use Maven Wrapper (Included):
```bash
# Use the included Maven wrapper instead of installing Maven
# All commands below use ./mvnw instead of mvn
```

### Step 2: Database Setup

#### MySQL Setup (Required):
```sql
-- Open MySQL Command Line or MySQL Workbench
-- Run these commands:

CREATE DATABASE powermet_users;
CREATE DATABASE powermet_devices;

CREATE USER 'powermet_user'@'localhost' IDENTIFIED BY 'powermet_pass';
GRANT ALL PRIVILEGES ON powermet_users.* TO 'powermet_user'@'localhost';
GRANT ALL PRIVILEGES ON powermet_devices.* TO 'powermet_user'@'localhost';
FLUSH PRIVILEGES;

-- Test connection
SELECT 'Database setup complete' AS status;
```

#### MongoDB Setup (Optional - for advanced features):
```bash
# Install MongoDB Community Edition
# Start MongoDB service
# Database will be created automatically
```

### Step 3: Build & Run Services

#### Method 1: Automated Script (Recommended)
```bash
# Navigate to project directory
cd d:\powermet-website-microservices

# Make build script executable and run
build-and-run.bat
```

#### Method 2: Manual Step-by-Step

**Terminal 1 - Build Project:**
```bash
cd d:\powermet-website-microservices
mvn clean install -DskipTests
```

**Terminal 2 - Start Eureka Server:**
```bash
cd eureka-server
mvn spring-boot:run
```
⏳ Wait until you see "Started EurekaServerApplication" (about 30 seconds)

**Terminal 3 - Start User Service:**
```bash
cd user-service
mvn spring-boot:run
```
⏳ Wait for "Started UserServiceApplication"

**Terminal 4 - Start Data Ingestion Service:**
```bash
cd data-ingestion-service
mvn spring-boot:run
```

**Terminal 5 - Start API Gateway:**
```bash
cd api-gateway
mvn spring-boot:run
```

### Step 4: Verify Setup

#### Check Eureka Dashboard:
- Open: http://localhost:8761
- You should see services registered

#### Check API Gateway:
- Open: http://localhost:8080/actuator/health
- Should return: `{"status":"UP"}`

### Step 5: Test Your ESP32 Integration

#### Update ESP32 Code:
```cpp
// Change this line in your ESP32 code:
#define SERVER_URL "http://YOUR_COMPUTER_IP:8080/api/v1/data/ingest"

// For local testing:
#define SERVER_URL "http://192.168.1.100:8080/api/v1/data/ingest"
// Replace 192.168.1.100 with your computer's IP address
```

#### Test Data Ingestion:
```bash
# Test with curl (simulates ESP32):
curl -X POST http://localhost:8080/api/v1/data/ingest \
  -H "Content-Type: application/json" \
  -d '{
    "deviceId": "ESP32_TEST_001",
    "timestamp": 1694775600000,
    "voltage": 230.5,
    "current": 5.2,
    "power": 1198.6,
    "energy": 15.75,
    "rssi": -65
  }'
```

Expected Response:
```json
{
  "success": true,
  "message": "Data received and stored successfully!",
  "readingId": "60f1b2..."
}
```

## 🔧 Troubleshooting Common Issues

### Issue 1: "mvn not recognized"
**Solution:**
- Install Maven or use the wrapper: `./mvnw` instead of `mvn`
- Add Maven to PATH environment variable

### Issue 2: Port Already in Use
**Solution:**
```bash
# Find and kill process using the port
netstat -ano | findstr :8080
taskkill /PID <PID_NUMBER> /F
```

### Issue 3: Database Connection Failed
**Solution:**
- Verify MySQL is running: `services.msc` → MySQL80
- Check credentials in `application.yml` files
- Test connection: `mysql -u powermet_user -p`

### Issue 4: Java Version Issues
**Solution:**
```bash
# Check Java version
java -version

# Should be Java 17 or higher
# Download from: https://adoptium.net/
```

### Issue 5: Services Not Registering with Eureka
**Solution:**
- Start Eureka server first
- Wait 30 seconds between starting services
- Check http://localhost:8761 for registered services

## 📱 Using Your Smart Meter Website

### For Consumers (Meter Owners):

1. **Create Account:**
   - Register with your meter serial number
   - Role: CONSUMER

2. **View Dashboard:**
   - Real-time energy consumption
   - Monthly usage trends
   - Bill estimation
   - Power quality metrics

3. **Access URLs:**
   - Dashboard: `http://localhost:8080/api/v1/consumer/dashboard/1`
   - Energy Usage: `http://localhost:8080/api/v1/consumer/energy-usage/1`

### For DISCOM Staff:

1. **Login with Admin Credentials:**
   - Role: DISCOM_ADMIN or DISCOM_OPERATOR

2. **Monitor Grid:**
   - Device hierarchy management
   - Tamper detection alerts
   - Load analysis
   - Revenue analytics

3. **Access URLs:**
   - Dashboard: `http://localhost:8080/api/v1/discom/dashboard/NORTH_REGION`
   - Device Status: `http://localhost:8080/api/v1/discom/device-status/NORTH_REGION`

## 🔐 Security Features

### Authentication:
- JWT token-based authentication
- Role-based access control (RBAC)
- Session management

### Data Protection:
- Encrypted data transmission
- Tamper detection algorithms
- Data integrity validation
- Audit logging

### Device Security:
- Unique device authentication
- Signal quality monitoring
- Anomaly detection

## 📊 Key Features Working

✅ **ESP32 Data Ingestion** - Your hardware sends data securely  
✅ **Real-time Monitoring** - Live energy consumption tracking  
✅ **Hierarchical Device Management** - Organized by region/circle/division  
✅ **Tamper Detection** - Automatic alerts for suspicious activity  
✅ **Dual Dashboards** - Separate interfaces for consumers and DISCOM  
✅ **Role-based Security** - Different access levels  
✅ **Scalable Architecture** - Microservices for growth  
✅ **Failsafe Design** - Redundancy and error handling  

## 🚀 Next Steps

1. **Production Deployment:**
   - Configure SSL/HTTPS
   - Set up external databases
   - Deploy to cloud (AWS/Azure/GCP)

2. **Mobile App:**
   - React Native or Flutter app
   - Push notifications
   - Offline capability

3. **Advanced Analytics:**
   - Machine learning predictions
   - Energy optimization suggestions
   - Grid forecasting

4. **Integration:**
   - External billing systems
   - Government reporting
   - Third-party analytics

## 📞 Support

If you encounter issues:
1. Check the troubleshooting section above
2. Verify all prerequisites are installed
3. Ensure databases are running
4. Check service logs for error messages

Your Smart Meter Website is now ready! 🎉

The system handles:
- ✅ 20+ meters with unique identification
- ✅ Hierarchical organization for easy management
- ✅ Tamper detection and alerting
- ✅ Consumer and DISCOM separate dashboards
- ✅ Data security and integrity
- ✅ Scalable microservices architecture