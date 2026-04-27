package com.saif.whatsapp_chatbot.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MessageResponse {
    private String sender;
    private String reply;
    private String status;
}