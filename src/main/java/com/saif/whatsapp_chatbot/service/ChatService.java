package com.saif.whatsapp_chatbot.service;

import com.saif.whatsapp_chatbot.dto.request.MessageRequest;
import com.saif.whatsapp_chatbot.dto.response.MessageResponse;

public interface ChatService {
    MessageResponse processMessage(MessageRequest request);
}