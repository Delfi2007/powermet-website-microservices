@echo off
echo Installing Maven...

REM Check if Java is installed
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or higher first
    pause
    exit /b 1
)

REM Download Maven if not exists
if not exist "apache-maven-3.9.9" (
    echo Downloading Maven 3.9.9...
    powershell -Command "Invoke-WebRequest -Uri 'https://archive.apache.org/dist/maven/maven-3/3.9.9/binaries/apache-maven-3.9.9-bin.zip' -OutFile 'maven.zip'"
    
    echo Extracting Maven...
    powershell -Command "Expand-Archive -Path 'maven.zip' -DestinationPath '.'"
    del maven.zip
)

REM Set up Maven environment
set MAVEN_HOME=%cd%\apache-maven-3.9.9
set PATH=%MAVEN_HOME%\bin;%PATH%

echo Maven installed successfully!
echo Running compilation...

REM Compile the project
mvn clean compile -DskipTests

echo.
echo If compilation succeeded, you can now run: build-and-run.bat
pause