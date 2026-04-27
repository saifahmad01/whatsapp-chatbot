package com.saif.whatsapp_chatbot.dto.request;

import lombok.Data;

@Data
public class MessageRequest {
    private String sender;
    private String message;
}