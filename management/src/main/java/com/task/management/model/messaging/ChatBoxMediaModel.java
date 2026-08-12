package com.task.management.model.messaging;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "chatBoxMedia")

@NoArgsConstructor
@AllArgsConstructor

@Getter
@Setter

@ToString

public class ChatBoxMediaModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String sendersId;
    private String receiversId;
    private String mediaName;
    private String seenType;
    private String mediaStatus;
    
}
