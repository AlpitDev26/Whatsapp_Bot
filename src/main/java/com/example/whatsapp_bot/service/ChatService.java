package com.example.whatsapp_bot.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class ChatService {

    private static final Logger logger = LoggerFactory.getLogger(ChatService.class);

    public String processMessage(String inputMessage) {
        if (inputMessage == null || inputMessage.trim().isEmpty()) {
            logger.warn("Received empty or null message from webhook.");
            return "I don't understand";
        }

        String cleanedMessage = inputMessage.trim().toLowerCase();
        
        logger.info("Processing categorized message: '{}'", cleanedMessage);

        switch (cleanedMessage) {
            case "hi":
                return "Hello";
            case "bye":
                return "Goodbye";
            default:
                return "I don't understand";
        }
    }
}
