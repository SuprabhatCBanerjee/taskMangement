package com.task.management.model.messaging;

import java.time.LocalDateTime;

import com.task.management.model.user.UserModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "user_chat_box")

@Getter
@Setter

public class UserChatBox {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    // private long userId;
    // private long chatBoxId;
    private LocalDateTime joinedAt; 

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private UserModel user;

    @ManyToOne
    @JoinColumn(name = "chat_box_id")
    private ChatBoxModel chatBoxModel;
}
