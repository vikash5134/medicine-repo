@echo off
echo Medicine Inventory Quick Start
echo ==============================
echo.
echo Step 1: Checking if MySQL is running...
tasklist /FI "IMAGENAME eq mysqld.exe" 2>NUL | find /I /N "mysqld.exe">NUL
if "%ERRORLEVEL%"=="0" (
    echo MySQL is running!
) else (
    echo WARNING: MySQL might not be running. Please start MySQL service.
    echo You can start it with: net start mysql
    pause
)

echo.
echo Step 2: Creating database if it doesn't exist...
mysql -u root -pWJ28@krhps -e "CREATE DATABASE IF NOT EXISTS medicine_inventory;" 2>NUL
if "%ERRORLEVEL%"=="0" (
    echo Database created/verified successfully!
) else (
    echo WARNING: Could not connect to MySQL. Please check your credentials.
    echo Make sure MySQL is running and password is correct.
    pause
)

echo.
echo Step 3: Starting Spring Boot application...
mvn spring-boot:run

pause