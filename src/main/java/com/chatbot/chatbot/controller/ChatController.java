package com.chatbot.chatbot.controller;

import com.chatbot.chatbot.model.MessageRequest;
import com.chatbot.chatbot.model.ResponseMessage;
import com.chatbot.chatbot.service.ChatService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class ChatController {

    
    @Autowired
    private ChatService chatService;

    
    @GetMapping("/")
    public String home() {
        return "Chatbot is running 🚀";
    }

    
    @PostMapping("/webhook")
    public ResponseMessage handleUserMessage(@RequestBody MessageRequest request) {

        
        String userMessage = request.getMessage();

        
        System.out.println("Received message from user: " + userMessage);

        
        String botReply = chatService.getReply(userMessage);

        
        return new ResponseMessage(botReply);
    }
}