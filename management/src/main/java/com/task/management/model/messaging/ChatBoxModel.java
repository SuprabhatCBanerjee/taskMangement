package com.task.management.model.messaging;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "chatBox")

@NoArgsConstructor
@AllArgsConstructor

@Getter
@Setter

@ToString

public class ChatBoxModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    
    private String chatBoxName;
    private Boolean isGroup = false;
    private LocalDateTime createdAt;
    // private String sendersId;
    // private String receiversId;
    // private String message;
    // private String seenType;
    // private String status;
    @OneToMany(mappedBy = "chatBoxModel")
    private List<UserChatBox> userChatBox;


    @OneToMany(mappedBy = "chatBoxModel")
    private List<MessageBoxModel> messageBox;

    @PrePersist
    protected void create(){
        this.createdAt = LocalDateTime.now();
    }
    
}
