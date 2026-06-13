package com.example.demo.Services;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Message;
import com.example.demo.Enums.MessageType;
import com.example.demo.Notification.NotificationChannel;
import com.example.demo.Notification.NotificationFacotry;
import com.example.demo.Notification.impl.EmailNotificationChannel;
import com.example.demo.Notification.impl.SMSNotificationChannel;
import com.example.demo.Notification.impl.WhatsAppNotificationChannel;

@Service
public class NotificationService {
    
    
    private final NotificationFacotry factory;

    public NotificationService(NotificationFacotry factory) {  // injected
        this.factory = factory;
    };

    public void executeNotification(Message message) {
        factory.getChannel(message.getMessageType()).sendNotification(message);
    };
    
}
