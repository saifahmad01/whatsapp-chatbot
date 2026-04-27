package com.saif.whatsapp_chatbot.service.impl;

import com.saif.whatsapp_chatbot.dto.request.MessageRequest;
import com.saif.whatsapp_chatbot.dto.response.MessageResponse;
import com.saif.whatsapp_chatbot.service.ChatService;
import org.springframework.stereotype.Service;

@Service
public class ChatServiceImpl implements ChatService {

    @Override
    public MessageResponse processMessage(MessageRequest request) {

        String sender = request.getSender();
        String message = request.getMessage();

        if (message == null || message.trim().isEmpty()) {
            return new MessageResponse(sender, "Please send a message.", "failed");
        }

        message = message.trim().toLowerCase();

        String reply;

        if (message.equals("hi")) {
            reply = "Hello!";
        } else if (message.equals("bye")) {
            reply = "Goodbye!";
        } else {
            reply = "Only 'Hi' and 'Bye' are supported.";
        }

        return new MessageResponse(sender, reply, "success");
    }
}