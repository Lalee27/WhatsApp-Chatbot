package com.chatbot.chatbot.service;

import org.springframework.stereotype.Service;

@Service
public class ChatService {

    public String getReply(String message) {

        if (message == null || message.trim().isEmpty()) {
            return "Invalid message";
        }

        message = message.toLowerCase().trim();

        switch (message) {
            case "hi":
                return "Hello";
            case "hello":
                return "Hi there";
            case "bye":
                return "Goodbye";
            case "how are you":
                return "I'm fine, thanks!";
            case "thanks":
                return "You're welcome";
            default:
                return "Sorry, I don't understand ";
        }
    }
}