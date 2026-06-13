package com.example.demo.Notification.impl;

import com.example.demo.Entity.Message;
import com.example.demo.Enums.MessageType;
import com.example.demo.Notification.NotificationChannel;

public class WhatsAppNotificationChannel implements NotificationChannel{
    public void sendNotification(Message message){
        // send notification through the SMS
        System.out.println(" SMS message sent ");
    }
        public MessageType getSupportedType() { return MessageType.WHATSAPP; }
}
