package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Message;
import com.example.demo.Services.NotificationService;
@RestController
@RequestMapping("/api/v1/notifications")
public class NotificationController {
    
    private final NotificationService notificationService;

    public NotificationController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }
    @PostMapping("/send")
    public ResponseEntity<String> sendNotification(@RequestBody Message message) {
        // Pass the messageType directly from the object to your service
        notificationService.executeNotification(message);
        return ResponseEntity.ok("Dispatched!");
    }
}
