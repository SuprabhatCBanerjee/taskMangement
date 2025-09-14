package com.task.management.model.messaging;

import java.time.LocalDateTime;
import java.util.List;

import com.task.management.model.user.UserModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "message_box")

@Getter
@Setter

public class MessageBoxModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;


    private String content;
    private String type;
    private LocalDateTime createdAt;


    @ManyToOne
    @JoinColumn(name = "user_id",referencedColumnName = "userId")
    private UserModel user;


    @ManyToOne
    @JoinColumn(name = "chat_box_id")
    private ChatBoxModel chatBoxModel;


    @OneToMany(mappedBy = "messageBoxModel")
    private List<MessageStatusModel> messageStatusModels;


    @PrePersist
    protected void create(){
        this.createdAt = LocalDateTime.now();
    }
}
