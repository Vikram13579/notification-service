package com.example.demo.Notification;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;

import com.example.demo.Enums.MessageType;
import com.example.demo.Notification.Singleton.EmailChannelSingleton;
import com.example.demo.Notification.Singleton.SMSChannelSingleton;
import com.example.demo.Notification.Singleton.WtsAppChannelSingelton;
@Component
public class NotificationFacotry {
    // so creating the notification factory.. task is to .. send the single class everytime..that message type is called
    

    private final Map<MessageType, NotificationChannel> channelMap;

    public NotificationFactory(List<NotificationChannel> channels) {
        // Spring auto-collects all NotificationChannel beans into this list
        this.channelMap = channels.stream()
            .collect(Collectors.toMap(
                c -> c.getSupportedType(), // you'd add this method to the interface
                c -> c
            ));
    }

    public NotificationChannel getChannel(MessageType type) {
        NotificationChannel channel = channelMap.get(type);
        if (channel == null) throw new IllegalArgumentException("No channel for: " + type);
        return channel;
    }
}
