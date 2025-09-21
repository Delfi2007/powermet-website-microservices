@echo off
echo Starting Smart Meter Microservices...

echo.
echo Starting Eureka Server...
start "Eureka Server" cmd /k "cd eureka-server && mvn spring-boot:run"
timeout /t 30

echo.
echo Starting Config Server...
start "Config Server" cmd /k "cd config-server && mvn spring-boot:run"
timeout /t 20

echo.
echo Starting User Service...
start "User Service" cmd /k "cd user-service && mvn spring-boot:run"
timeout /t 15

echo.
echo Starting Device Service...
start "Device Service" cmd /k "cd device-service && mvn spring-boot:run"
timeout /t 15

echo.
echo Starting Data Ingestion Service...
start "Data Ingestion Service" cmd /k "cd data-ingestion-service && mvn spring-boot:run"
timeout /t 15

echo.
echo Starting Analytics Service...
start "Analytics Service" cmd /k "cd analytics-service && mvn spring-boot:run"
timeout /t 15

echo.
echo Starting API Gateway...
start "API Gateway" cmd /k "cd api-gateway && mvn spring-boot:run"

echo.
echo All services are starting up...
echo Check the individual windows for startup progress
echo.
echo Access points:
echo - Eureka Dashboard: http://localhost:8761
echo - API Gateway: http://localhost:8080
echo - Consumer Dashboard: http://localhost:8080/consumer
echo - DISCOM Dashboard: http://localhost:8080/discom
echo.
pause