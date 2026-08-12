package com.task.management.model.notification;

import java.time.LocalDateTime;

import com.task.management.model.user.UserModel;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name = "notifications")

@NoArgsConstructor
@AllArgsConstructor

@Getter
@Setter

@ToString

public class NotificationModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;


    @ManyToOne
    @JoinColumn(name = "sender_id")
    private UserModel sender;

    @ManyToOne
    @JoinColumn(name = "recipient_id")
    private UserModel recipient;
    

    private String message;


    @Enumerated(EnumType.STRING)
    private NotificationTypeEnum notificationType;


    @Enumerated(EnumType.STRING)
    private NotifiationStatusEnum readStatus = NotifiationStatusEnum.UNREAD;


    private LocalDateTime createdAt;

    @PrePersist
    protected void create(){
        this.createdAt = LocalDateTime.now();
    }

}
