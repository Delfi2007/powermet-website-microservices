@echo off
echo Starting PowerMet Frontend Server...
echo.

cd frontend

echo Opening PowerMet Smart Grid Website...
echo.
echo ================================
echo    FRONTEND ACCESS METHODS
echo ================================
echo.
echo Method 1: Direct File Access (Recommended)
echo 1. Open Windows File Explorer
echo 2. Navigate to: %cd%
echo 3. Double-click on index.html
echo.
echo Method 2: Local Web Server (If available)
echo - Python: python -m http.server 3000
echo - Node.js: npx http-server -p 3000
echo - PHP: php -S localhost:3000
echo.
echo ================================
echo    LOGIN CREDENTIALS
echo ================================
echo.
echo Smart Meter Consumer:
echo   Username: TN_SM_0001 (or any TN_SM_0001-1000)
echo   Password: Any password
echo   Access: Personal consumption dashboard
echo.
echo ESP32 Monitoring:
echo   Username: TN_MS_ESP32
echo   Password: Any password
echo   Access: ESP32 live data monitoring
echo.
echo DISCOM Administrator:
echo   Username: admin@powermet.gov.in (or any email)
echo   Password: Any password
echo   Access: System-wide control center
echo.
echo ================================
echo    BACKEND SERVICES STATUS
echo ================================
echo.
echo Eureka Server: http://localhost:8761
echo API Gateway: http://localhost:8080
echo User Service: http://localhost:8081
echo.
echo Opening frontend directly...
start index.html

echo.
echo Press any key to exit...
pause