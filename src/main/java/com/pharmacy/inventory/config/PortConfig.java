package com.pharmacy.inventory.config;

import org.springframework.boot.web.server.WebServer;
import org.springframework.boot.web.servlet.context.ServletWebServerApplicationContext;
import org.springframework.context.ApplicationListener;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.stereotype.Component;

@Component
public class PortConfig implements ApplicationListener<ContextRefreshedEvent> {

    @Override
    public void onApplicationEvent(ContextRefreshedEvent event) {
        ServletWebServerApplicationContext context = (ServletWebServerApplicationContext) event.getApplicationContext();
        WebServer webServer = context.getWebServer();
        int port = webServer.getPort();
        System.out.println("=".repeat(60));
        System.out.println("APPLICATION STARTED SUCCESSFULLY!");
        System.out.println("Access the application at: http://localhost:" + port);
        System.out.println("=".repeat(60));
    }
}