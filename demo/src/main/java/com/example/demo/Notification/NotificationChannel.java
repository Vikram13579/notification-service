package com.example.demo.Notification;

import com.example.demo.Entity.Message;

public interface NotificationChannel {
    public void sendNotification(Message message);
}
