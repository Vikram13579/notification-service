package com.example.demo.Notification;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.Enums.MessageType;
import com.example.demo.Notification.Singleton.EmailChannelSingleton;
import com.example.demo.Notification.Singleton.SMSChannelSingleton;
import com.example.demo.Notification.Singleton.WtsAppChannelSingelton;

public class NotificationFacotry {
    // so creating the notification factory.. task is to .. send the single class everytime..that message type is called
    

    public static NotificationChannel getNotificationInstance(MessageType msgType){
            if(msgType == MessageType.SMS){
                return SMSChannelSingleton.getInstance();
            }
            else if(msgType == MessageType.EMAIL){
                return EmailChannelSingleton.getInstance();
            }
            else{
                return WtsAppChannelSingelton.getInstance();
            }
    }
}
