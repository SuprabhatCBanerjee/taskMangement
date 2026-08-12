package com.task.management.mapper.chat;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.task.management.dto.chat.MessageBoxDto;
import com.task.management.model.messaging.MessageBoxModel;

@Component
public class MessageBoxMapper {

    public MessageBoxModel toEntity(MessageBoxDto dto) {
        MessageBoxModel model = new MessageBoxModel();
        model.setContent(dto.getContent());
        return model;
    }

    public MessageBoxDto toDto(MessageBoxModel model) {
        MessageBoxDto dto = new MessageBoxDto();
        dto.setId(model.getId());
        dto.setRecipientId(model.getUser() == null ? null : model.getUser().getUserId());
        dto.setContent(model.getContent());
        dto.setCreatedAt(model.getCreatedAt() == null ? null : model.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yy HH:mm")));
        return dto;
    }
}
