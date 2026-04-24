package com.example.whatsappBot.service;

import org.springframework.stereotype.Service;

@Service

public class ChatService {
    public String generateReply(String message) {

        if (message == null || message.trim().isEmpty()) {
            return "Please send a valid message 😊";
        }

        String msg = message.trim().toLowerCase();

        switch (msg) {
            case "hi":
                return "Hello 👋";
            case "bye":
                return "Goodbye 👋";
            case "how are you":
                return "I'm doing great! Thanks for asking 😄";
            default:
                return "Sorry, I didn't understand that 🤔";
        }
    }
}
