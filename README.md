# Medicine Inventory Management System

A Spring Boot web application for managing medicine inventory in a pharmacy using MySQL database, JDBC, and Thymeleaf templates.

## Features

- Add new medicines to inventory
- View all medicines in a responsive table
- Edit existing medicine details
- Delete medicines from inventory
- Form validation
- Bootstrap UI styling

## Technologies Used

- Java 17
- Spring Boot 3.2.0
- Spring JDBC
- MySQL 8.0
- Thymeleaf
- Bootstrap 5.1.3
- Maven

## Prerequisites

- Java 17 or higher
- MySQL 8.0 or higher
- Maven 3.6 or higher

## Setup Instructions

1. **Clone/Download the project**
   ```
   Navigate to the medicine-inventory folder
   ```

2. **Setup MySQL Database**
   - Start MySQL server
   - Run the SQL script in `database-schema.sql` to create the database and tables
   - Update database credentials in `src/main/resources/application.properties` if needed

3. **Build and Run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Access the Application**
   - Open browser and go to: http://localhost:8080
   - You will be redirected to the medicines list page

## Database Configuration

Update the following properties in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/medicine_inventory
spring.datasource.username=your_username
spring.datasource.password=your_password
```

## Project Structure

```
src/
├── main/
│   ├── java/com/pharmacy/inventory/
│   │   ├── controller/          # Web controllers
│   │   ├── model/              # Entity classes
│   │   ├── repository/         # Data access layer
│   │   ├── service/            # Business logic
│   │   └── MedicineInventoryApplication.java
│   └── resources/
│       ├── templates/          # Thymeleaf templates
│       └── application.properties
```

## API Endpoints

- `GET /` - Redirects to medicines list
- `GET /medicines` - View all medicines
- `GET /medicines/new` - Add new medicine form
- `POST /medicines` - Save new medicine
- `GET /medicines/edit/{id}` - Edit medicine form
- `POST /medicines/update/{id}` - Update medicine
- `GET /medicines/delete/{id}` - Delete medicine