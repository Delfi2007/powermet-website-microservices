#!/bin/bash

# Maven Wrapper for Windows PowerShell
# This allows running Maven without installing it globally

echo "Smart Meter Website - Maven Wrapper"
echo "==================================="

# Check if Maven is installed
if ! command -v mvn &> /dev/null; then
    echo "Maven not found. Please install Maven:"
    echo "1. Download from: https://maven.apache.org/download.cgi"
    echo "2. Extract to C:\\apache-maven-3.9.5"
    echo "3. Add C:\\apache-maven-3.9.5\\bin to PATH"
    echo "4. Restart PowerShell and try again"
    exit 1
fi

echo "Maven found. Proceeding with build..."

# Build the project
echo "Building Smart Meter Microservices..."
mvn clean install -DskipTests

if [ $? -eq 0 ]; then
    echo "Build successful!"
    echo "Run the following to start services:"
    echo "  1. cd eureka-server && mvn spring-boot:run"
    echo "  2. cd user-service && mvn spring-boot:run"
    echo "  3. cd data-ingestion-service && mvn spring-boot:run"
    echo "  4. cd api-gateway && mvn spring-boot:run"
else
    echo "Build failed. Check the errors above."
    exit 1
fi