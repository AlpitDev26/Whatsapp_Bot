package com.example.whatsapp_bot.controller;

import com.example.whatsapp_bot.model.MessageRequest;
import com.example.whatsapp_bot.model.MessageResponse;
import com.example.whatsapp_bot.service.ChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private static final Logger logger = LoggerFactory.getLogger(WebhookController.class);
    
    private final ChatService chatService;

    public WebhookController(ChatService chatService) {
        this.chatService = chatService;
    }

    @PostMapping
    public MessageResponse receiveMessage(@RequestBody(required = false) MessageRequest request) {
        logger.info("Webhook endpoint hit with a new incoming POST request.");
        
        String rawInput = (request != null) ? request.getMessage() : null;
        String replyText = chatService.processMessage(rawInput);
        
        return new MessageResponse(replyText);
    }
}
