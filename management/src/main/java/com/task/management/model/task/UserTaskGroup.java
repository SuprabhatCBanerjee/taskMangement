package com.task.management.model.task;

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
@Table(name = "user_task_group")

@Getter
@Setter

public class UserTaskGroup {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private UserModel user;

    @ManyToOne
    @JoinColumn(name = "task_box_id")
    private TaskGroupModel taskGroupModel;


    private LocalDateTime joindedAt;


    protected void joined(){
        this.joindedAt = LocalDateTime.now();
    }
}
