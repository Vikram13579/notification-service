package com.example.demo.Entity; // lowercase package names

import com.example.demo.Enums.MessageType;

public class Message {
    private MessageType messageType;
    private String message;

    // Parameterized constructor to actually map incoming data
    public Message(MessageType messageType, String message) {
        this.messageType = messageType;
        this.message = message;
    }

    // Default constructor (Needed if you are using JSON libraries like Jackson)
    public Message() {
    }

    public MessageType getMessageType() {
        return messageType;
    }

    public String getMessage() {
        return message;
    }
}