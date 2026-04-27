package com.saif.whatsapp_chatbot.controller;

import com.saif.whatsapp_chatbot.dto.request.MessageRequest;
import com.saif.whatsapp_chatbot.dto.response.MessageResponse;
import com.saif.whatsapp_chatbot.service.ChatService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/webhook")
public class ChatController {

    private static final Logger log = LoggerFactory.getLogger(ChatController.class);

    @Autowired
    private ChatService chatService;

    /**
     * Endpoint to receive incoming WhatsApp messages
     */
    @PostMapping
    public ResponseEntity<MessageResponse> handleIncomingMessage(
            @RequestBody MessageRequest request) {

        // Basic logging for incoming request
        log.info("Received message from: {}", request.getSender());
        log.info("Message content: {}", request.getMessage());

        // Process message using service layer
        MessageResponse response = chatService.processMessage(request);

        // Log response before sending back
        log.info("Reply sent to {} -> {}", request.getSender(), response.getReply());

        return ResponseEntity.ok(response);
    }
}