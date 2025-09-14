package com.task.management.service.messaging;

import java.util.List;

import com.task.management.dto.chat.MessageBoxDto;
import com.task.management.model.task.UserIdRequest;

public interface ChatService {

    public boolean sendChat(MessageBoxDto dto);

    // 
    public List<MessageBoxDto> getChat(UserIdRequest userId);
    
} 