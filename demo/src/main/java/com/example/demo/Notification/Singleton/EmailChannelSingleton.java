package com.example.demo.Notification.Singleton;

import com.example.demo.Notification.impl.EmailNotificationChannel;

public class EmailChannelSingleton{
    public  static final EmailNotificationChannel email= new EmailNotificationChannel();
    public static EmailNotificationChannel getInstance(){
        return email;
    }
}