package com.example.demo.Notification.Singleton;

import com.example.demo.Notification.impl.WhatsAppNotificationChannel;

public class WtsAppChannelSingelton{
    public  static final WhatsAppNotificationChannel wtsapp= new WhatsAppNotificationChannel();
    public static WhatsAppNotificationChannel getInstance(){
        return wtsapp;
    }
}