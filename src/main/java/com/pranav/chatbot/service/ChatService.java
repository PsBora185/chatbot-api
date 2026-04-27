package com.pranav.chatbot.service;

import com.pranav.chatbot.dto.MessageDto;
import com.pranav.chatbot.entity.Message;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;

@Service
public class ChatService {

    private final Map<String, String> replies = Map.of(
            "hi", "Hello",
            "help", "hi , help , bye",
            "bye", "Goodbye"
    );

    private final List<Message> messages = new ArrayList<>();

    public String respond(MessageDto msg) {

        Message message = new Message(msg.getUsername(), msg.getMessage());
        System.out.println(message.getUsername() + " send " + message.getText() + " at " + message.getTimestamp());
        messages.add(message);

        return replies.getOrDefault(message.getText().toLowerCase(), "See help for available options.");
    }

    public List<Message> getAll() {
        return messages;
    }
}
