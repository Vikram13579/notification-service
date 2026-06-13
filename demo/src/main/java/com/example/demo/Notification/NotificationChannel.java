package com.example.demo.Notification;

import com.example.demo.Entity.Message;
import com.example.demo.Enums.MessageType;

public interface NotificationChannel {
    public void sendNotification(Message message);
    public  MessageType getSupportedType();
}
