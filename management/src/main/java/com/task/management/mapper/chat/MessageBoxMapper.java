package com.task.management.mapper.chat;

import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Component;

import com.task.management.dto.chat.MessageBoxDto;
import com.task.management.mapper.UserMapper;
import com.task.management.model.messaging.MessageBoxModel;

@Component
public class MessageBoxMapper {

    private final ChatBoxMapper chatBoxMapper = new ChatBoxMapper();
    private final UserMapper userMapper = new UserMapper();

    //
    public MessageBoxModel toEntity(MessageBoxDto dto){
        MessageBoxModel messageBoxModel = new MessageBoxModel();
        messageBoxModel.setContent(dto.getContent());
        return messageBoxModel;
    }

    //
    public MessageBoxDto toDto(MessageBoxModel messageBoxModel){
        MessageBoxDto dto = new MessageBoxDto();
        dto.setId(messageBoxModel.getId());
        dto.setRecipientId(userMapper.toDto(messageBoxModel.getUser()).getUserId());
        dto.setContent(messageBoxModel.getContent());
        dto.setCreatedAt(messageBoxModel.getCreatedAt().format(DateTimeFormatter.ofPattern("dd/MM/yy HH:mm")));
        return dto;
    }

}
