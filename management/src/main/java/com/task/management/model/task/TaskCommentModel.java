package com.task.management.model.task;

import com.task.management.model.user.UserModel;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;

import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name =  "task_comments")

@Getter
@Setter
@NoArgsConstructor
public class TaskCommentModel {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;
    
    @ManyToOne
    @JoinColumn(name = "task_id", referencedColumnName = "taskId")
    private TaskModel task;


    private String comment;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private UserModel user;
    
    public TaskCommentModel(String taskId, String comment) {
        this.comment = comment;
    }   

    //
   

}
