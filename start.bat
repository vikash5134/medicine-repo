@echo off
echo Medicine Inventory System - Starting...
echo.

REM Check if MySQL is running
echo Checking MySQL service...
sc query mysql >nul 2>&1
if %errorlevel% == 0 (
    echo MySQL service found.
) else (
    echo MySQL service not found. Trying to start...
    net start mysql >nul 2>&1
)

echo.
echo Starting application...
mvn spring-boot:run

pause