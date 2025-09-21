@echo off
echo Starting Smart Meter Microservices...
echo.

REM Check Maven
if not exist "apache-maven-3.9.9\bin\mvn.cmd" (
    echo Maven not found. Please run install-maven.bat first.
    pause
    exit /b 1
)

REM Clean compile first
echo Compiling projects...
apache-maven-3.9.9\bin\mvn clean compile -DskipTests -q
if %errorlevel% neq 0 (
    echo Compilation failed! Please check errors.
    pause
    exit /b 1
)

echo.
echo ================================
echo    STARTING MICROSERVICES
echo ================================
echo.
echo 1. Starting Eureka Server (Service Registry)...
echo    URL: http://localhost:8761
start "Eureka Server" cmd /k "cd eureka-server && ..\apache-maven-3.9.9\bin\mvn spring-boot:run"

timeout /t 15 /nobreak > nul
echo.
echo 2. Starting User Service (Authentication)...
echo    URL: http://localhost:8081
start "User Service" cmd /k "cd user-service && ..\apache-maven-3.9.9\bin\mvn spring-boot:run"

timeout /t 10 /nobreak > nul
echo.
echo 3. Starting API Gateway (Main Entry Point)...
echo    URL: http://localhost:8080
start "API Gateway" cmd /k "cd api-gateway && ..\apache-maven-3.9.9\bin\mvn spring-boot:run"

echo.
echo ================================
echo    SERVICES STARTING...
echo ================================
echo.
echo Please wait for all services to start (about 2-3 minutes)
echo.
echo Once started, you can access:
echo - Eureka Dashboard: http://localhost:8761
echo - API Gateway Health: http://localhost:8080/actuator/health
echo - User Service Health: http://localhost:8081/actuator/health
echo.
echo Press any key to open Eureka Dashboard...
pause
start http://localhost:8761

echo.
echo To test the API, try this curl command:
echo curl -X POST http://localhost:8080/api/v1/auth/login -H "Content-Type: application/json" -d "{\"email\":\"test@example.com\",\"password\":\"password\"}"
echo.
pause