package com.task.management.model.messaging;

import java.time.LocalDateTime;

import com.task.management.model.user.UserModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "message_status")

@Getter
@Setter

public class MessageStatusModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;    

    // private long messageId;

    // private long userId;

    private LocalDateTime readAt;


    @ManyToOne
    @JoinColumn(name = "message_id")
    private MessageBoxModel messageBoxModel;


    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private UserModel user;


    @PrePersist
    protected void create(){
        this.readAt = LocalDateTime.now();
    }
}
