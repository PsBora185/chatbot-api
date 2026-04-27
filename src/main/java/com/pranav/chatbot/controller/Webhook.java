package com.pranav.chatbot.controller;


import com.pranav.chatbot.dto.MessageDto;
import com.pranav.chatbot.entity.Message;
import com.pranav.chatbot.service.ChatService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/webhook")
@RequiredArgsConstructor
public class Webhook {

    private final ChatService service;

    @PostMapping
    public ResponseEntity<String> respond(@RequestBody MessageDto msg){
        return ResponseEntity.ok(service.respond(msg));
    }

    @GetMapping
    public ResponseEntity<List<Message>> getAllMessages(){
        return ResponseEntity.ok(service.getAll());
    }
}
