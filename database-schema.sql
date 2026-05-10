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