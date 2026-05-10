package com.pharmacy.inventory.config;

import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DatabaseConfig {

    private final JdbcTemplate jdbcTemplate;

    public DatabaseConfig(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void checkDatabaseConnection() {
        try {
            Integer count = jdbcTemplate.queryForObject("SELECT COUNT(*) FROM medicines", Integer.class);
            System.out.println("Database connected! Found " + count + " medicines in inventory.");
        } catch (Exception e) {
            System.err.println("Database connection issue: " + e.getMessage());
            System.err.println("Please ensure MySQL is running and accessible.");
        }
    }
}