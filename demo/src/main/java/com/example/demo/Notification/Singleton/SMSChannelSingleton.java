package com.example.demo.Notification.Singleton;

import com.example.demo.Notification.impl.SMSNotificationChannel;

public class SMSChannelSingleton{
    public  static final SMSNotificationChannel sms= new SMSNotificationChannel();
    public static SMSNotificationChannel getInstance(){
        return sms;
    }
}