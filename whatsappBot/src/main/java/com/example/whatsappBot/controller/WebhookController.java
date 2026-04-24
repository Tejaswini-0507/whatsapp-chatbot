package com.example.whatsappBot.controller;

import com.example.whatsappBot.dto.MessageRequest;
import com.example.whatsappBot.dto.MessageResponse;
import com.example.whatsappBot.service.ChatService;

import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
@RequestMapping("/api")

public class WebhookController {

    private final ChatService chatService;
    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);

    public WebhookController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping("/webhook")
    public MessageResponse handleMessage(@RequestBody MessageRequest request) {

        logger.info("Incoming message: {}", request.getMessage());

        String reply = chatService.generateReply(request.getMessage());

        logger.info("Reply sent: {}", reply);

        return new MessageResponse(reply);
    }

    // Health check (bonus point 💯)
    @GetMapping("/")
    public String home() {
        return "WhatsApp Chatbot is running ";
    }
}
