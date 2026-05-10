# Medicine Inventory Setup Guide

## Prerequisites
1. **Java 17** or higher
2. **MySQL 8.0** or higher
3. **Maven 3.6** or higher

## Database Setup

### Step 1: Install and Start MySQL
1. Download and install MySQL from https://dev.mysql.com/downloads/mysql/
2. Start MySQL service
3. Connect to MySQL using command line or MySQL Workbench

### Step 2: Create Database and Tables
Run the following SQL commands:

```sql
-- Create database
CREATE DATABASE IF NOT EXISTS medicine_inventory;
USE medicine_inventory;

-- Create medicines table
CREATE TABLE medicines (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    manufacturer VARCHAR(255) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    quantity INT NOT NULL,
    expiry_date DATE,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);

-- Insert sample data
INSERT INTO medicines (name, manufacturer, price, quantity, expiry_date, description) VALUES
('Paracetamol 500mg', 'PharmaCorp', 5.99, 100, '2025-12-31', 'Pain reliever and fever reducer'),
('Amoxicillin 250mg', 'MediLab', 12.50, 50, '2025-06-30', 'Antibiotic for bacterial infections'),
('Ibuprofen 400mg', 'HealthPlus', 8.75, 75, '2025-09-15', 'Anti-inflammatory pain reliever'),
('Aspirin 100mg', 'CardioMed', 4.25, 200, '2026-03-20', 'Blood thinner and pain reliever'),
('Vitamin C 1000mg', 'NutriHealth', 15.99, 120, '2025-11-10', 'Immune system support supplement');
```

### Step 3: Update Database Configuration
Update `src/main/resources/application.properties` with your MySQL credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/medicine_inventory
spring.datasource.username=YOUR_MYSQL_USERNAME
spring.datasource.password=YOUR_MYSQL_PASSWORD
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

server.port=8081

spring.thymeleaf.cache=false
spring.thymeleaf.enabled=true
spring.thymeleaf.prefix=classpath:/templates/
spring.thymeleaf.suffix=.html
```

## Running the Application

### Method 1: Using Maven
```bash
cd medicine-inventory
mvn clean install
mvn spring-boot:run
```

### Method 2: Using JAR file
```bash
cd medicine-inventory
mvn clean package
java -jar target/medicine-inventory-1.0.0.jar
```

## Access the Application
- Open your browser and go to: http://localhost:8081
- You will see the Medicine Inventory management interface

## Troubleshooting

### Common Issues:

1. **Port already in use**: Change the port in `application.properties`
2. **Database connection failed**: 
   - Verify MySQL is running
   - Check username/password in `application.properties`
   - Ensure database `medicine_inventory` exists
3. **Maven build fails**: Ensure Java 17+ and Maven 3.6+ are installed

### Database Connection Test
You can test the database connection using MySQL command line:
```bash
mysql -u root -p
USE medicine_inventory;
SHOW TABLES;
```

## Features
- Add new medicines
- View all medicines in inventory
- Edit existing medicine details
- Delete medicines
- Form validation
- Responsive Bootstrap UI