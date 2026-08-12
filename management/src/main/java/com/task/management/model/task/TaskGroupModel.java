package com.task.management.model.task;

import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "task_group")

@Getter
@Setter

public class TaskGroupModel {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long taskBoxId;

    @OneToOne
    @JoinColumn(name = "task_id", referencedColumnName = "taskId")            
    @JsonIgnore
    private TaskModel task;

   
    private LocalDateTime createdAt;

    @PrePersist
    protected void create(){
        this.createdAt = LocalDateTime.now();
    }
}
