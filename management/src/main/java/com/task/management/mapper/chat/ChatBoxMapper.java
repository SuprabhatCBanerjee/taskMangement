package com.task.management.mapper.chat;

import org.springframework.stereotype.Component;

import com.task.management.dto.chat.ChatBoxDto;
import com.task.management.model.messaging.ChatBoxModel;

@Component
public class ChatBoxMapper {
    
    public ChatBoxDto toDto(ChatBoxModel chatBoxModel){
        ChatBoxDto dto = new ChatBoxDto();
        dto.setChatBoxName(chatBoxModel.getChatBoxName());
        dto.setId(chatBoxModel.getId());
        return dto;
    }
}
