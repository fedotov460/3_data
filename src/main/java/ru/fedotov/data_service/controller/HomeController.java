package ru.fedotov.data_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    
    @GetMapping("/")
    public String home() {
        return "<html><body>" +
               "<h1>User Event Data Service</h1>" +
               "<p>Service is running on port 8091</p>" +
               "<h3>Available Endpoints:</h3>" +
               "<ul>" +
               "<li><a href='/api/events'>GET /api/events</a> - Get all events</li>" +
               "<li><a href='/actuator/health'>GET /actuator/health</a> - Health check</li>" +
               "<li><a href='/info'>GET /info</a> - Service info</li>" +
               "<li><a href='/ping'>GET /ping</a> - Ping test</li>" +
               "</ul>" +
               "</body></html>";
    }
    
    @GetMapping("/ping")
    public String ping() {
        return "pong";
    }
    
    @GetMapping("/info")
    public String info() {
        return "User Event Data Service API v1.0";
    }
}
