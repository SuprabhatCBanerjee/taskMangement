package com.task.management.dto.chat;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class MessageBoxDto {
    private long id;
    private String recipientId;
    private String content;    
    private String createdAt;
}
