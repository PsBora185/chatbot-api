package com.pranav.chatbot.entity;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class Message {

    private String username;
    private String text;
    private LocalDateTime timestamp;

    public Message(String username, String text) {
        this.username = username;
        this.text = text;
        this.timestamp = LocalDateTime.now();
    }
}
