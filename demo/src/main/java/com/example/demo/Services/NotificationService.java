package com.example.demo.Services;

import org.springframework.stereotype.Service;

import com.example.demo.Entity.Message;
import com.example.demo.Enums.MessageType;
import com.example.demo.Notification.NotificationChannel;
import com.example.demo.Notification.impl.EmailNotificationChannel;
import com.example.demo.Notification.impl.SMSNotificationChannel;
import com.example.demo.Notification.impl.WhatsAppNotificationChannel;

@Service
public class NotificationService {
    NotificationChannel nC;
    public void executeNotification(Message message){

        if(message.getMessageType() == MessageType.SMS){
            nC = new SMSNotificationChannel();
        }else if(message.getMessageType() == MessageType.EMAIL){
            nC = new EmailNotificationChannel();
        }
        else{
            nC = new WhatsAppNotificationChannel();
        }

        nC.sendNotification(message);
    }
}
