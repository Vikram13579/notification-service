package com.example.demo.Notification.impl;

import com.example.demo.Entity.Message;
import com.example.demo.Notification.NotificationChannel;

public class EmailNotificationChannel implements NotificationChannel{
    public void sendNotification(Message message){
        // send notification through the webhook
        System.out.println("email notification sent");
    }
    
}
