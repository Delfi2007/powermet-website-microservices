@echo off
echo ========================================
echo   Smart Meter Website - Build and Run
echo ========================================
echo.

echo Step 1: Building the project...
echo.
call mvn clean install -DskipTests
if %errorlevel% neq 0 (
    echo ERROR: Build failed. Please check Maven installation.
    echo.
    echo Install Maven from: https://maven.apache.org/download.cgi
    echo Or use Maven Wrapper: ./mvnw instead of mvn
    pause
    exit /b 1
)

echo.
echo ========================================
echo   Build Successful! Starting Services...
echo ========================================
echo.

echo Starting Eureka Server (Service Discovery)...
start "Eureka Server" cmd /k "cd eureka-server && mvn spring-boot:run"
echo Waiting for Eureka to start...
timeout /t 45

echo.
echo Starting User Service (Authentication)...
start "User Service" cmd /k "cd user-service && mvn spring-boot:run"
timeout /t 20

echo.
echo Starting Data Ingestion Service (ESP32 Data)...
start "Data Ingestion" cmd /k "cd data-ingestion-service && mvn spring-boot:run"
timeout /t 20

echo.
echo Starting API Gateway (Main Entry Point)...
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"
timeout /t 25

echo.
echo ========================================
echo   All Services Started Successfully!
echo ========================================
echo.
echo Access Points:
echo   - Eureka Dashboard: http://localhost:8761
echo   - API Gateway: http://localhost:8080
echo   - Health Check: http://localhost:8080/actuator/health
echo.
echo ESP32 Configuration:
echo   Change SERVER_URL to: "http://YOUR_IP:8080/api/v1/data/ingest"
echo.
echo Test Data Ingestion:
echo   curl -X POST http://localhost:8080/api/v1/data/ingest \
echo     -H "Content-Type: application/json" \
echo     -d '{"deviceId":"ESP32_001","timestamp":1694775600000,"voltage":230.5,"current":5.2,"power":1198.6,"energy":15.75,"rssi":-65}'
echo.
echo Press any key to continue...
pause