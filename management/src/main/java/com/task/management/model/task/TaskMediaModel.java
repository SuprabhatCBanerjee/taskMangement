package com.task.management.model.task;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

import lombok.*;

@Entity
@Table(name = "taskMedia")

@NoArgsConstructor
@AllArgsConstructor

@Getter
@Setter

@ToString

public class TaskMediaModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @ManyToOne
    @JoinColumn(name = "task_id", referencedColumnName = "taskId")
    private TaskModel task;

    private String taskMediaName;

    @Column(name = "time_of_upload")
    private LocalDateTime timeOfUpload;

    private String mediaStatus;


    public TaskMediaModel( String taskMediaName, String mediaStatus) {
        // this.taskId = taskId;
        this.taskMediaName = taskMediaName;
        this.mediaStatus = mediaStatus;
    }


    @PrePersist
    protected void onUpload(){
        this.timeOfUpload = LocalDateTime.now();
    }

    

    

    


}
