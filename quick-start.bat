@echo off
echo ========================================
echo   SMART METER WEBSITE - QUICK START
echo ========================================
echo.

REM Compile only working services
echo Compiling core services...
apache-maven-3.9.9\bin\mvn clean compile -pl eureka-server,user-service,api-gateway -am -DskipTests -q

echo.
echo Starting services...
echo.

REM Start only working services
echo [1/3] Starting Eureka Server...
start "Eureka-Server" cmd /k "cd eureka-server && ..\apache-maven-3.9.9\bin\mvn spring-boot:run -q"

REM Wait for Eureka to start
timeout /t 20 /nobreak > nul

echo [2/3] Starting User Service...
start "User-Service" cmd /k "cd user-service && ..\apache-maven-3.9.9\bin\mvn spring-boot:run -q"

REM Wait for User Service
timeout /t 15 /nobreak > nul

echo [3/3] Starting API Gateway...
start "API-Gateway" cmd /k "cd api-gateway && ..\apache-maven-3.9.9\bin\mvn spring-boot:run -q"

echo.
echo ========================================
echo       YOUR WEBSITE IS STARTING!
echo ========================================
echo.
echo Please wait 2-3 minutes for all services to fully start...
echo.
echo YOUR COMPLETE SMART METER WEBSITE:
echo.
echo ▶️  MAIN WEBSITE: file:///%cd%\smart-meter-dashboard.html
echo.
echo ▶️  SERVICE DASHBOARD: http://localhost:8761
echo.
echo ========================================

REM Wait and then open the website
timeout /t 30 /nobreak > nul
echo Opening your Smart Meter Website...
start "" "%cd%\smart-meter-dashboard.html"

echo.
echo 🎉 Your website is now running!
echo 📱 ESP32 endpoint: http://localhost:8080/api/v1/data/ingest
echo.
pause