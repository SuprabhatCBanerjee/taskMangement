package com.task.management.model.task;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

import org.hibernate.annotations.NaturalId;

import com.task.management.model.user.UserModel;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "tasks")

@NoArgsConstructor
@AllArgsConstructor

@Getter
@Setter

@ToString

public class TaskModel {
    
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    @Column(name = "tast_title")
    private String tastTitle;
    private String taskDescription;

    @NaturalId
    @Column(unique = true, nullable = false)
    private String taskId;
    
    private String adminId;
    private String groupId;
    private String numberOfMembers;

    @Enumerated(EnumType.STRING)
    private TaskStatusEnum taskStatus = TaskStatusEnum.DONE;

    private String taskCategory;
    private String taskPriority;
    private LocalDateTime taskCreationDate;
    private String taskCompletionDate;
    private String dateOfStart;

    // private String userId;

    @OneToMany(mappedBy = "task", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TaskMediaModel> taskMedias = new ArrayList<>();

    @OneToMany(mappedBy = "task")
    private List<TaskCommentModel> commentModel = new ArrayList<>();


    //
    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "userId")
    private UserModel user;

    //for group work

    @OneToOne(mappedBy = "task")
    @com.fasterxml.jackson.annotation.JsonIgnore
    private TaskGroupModel taskGroupModel;
    
    // @OneToMany
    // @JoinColumn(name = "")
    // private List<UserModel> member;

    
    public TaskModel(String tastTitle, String taskDescription, String taskId, String adminId, String groupId,
            String numberOfMembers, String taskCategory, String taskPriority,
            String taskCompletionDate) {
        this.tastTitle = tastTitle;
        this.taskDescription = taskDescription;
        this.taskId = taskId;
        this.adminId = adminId;
        this.groupId = groupId;
        this.numberOfMembers = numberOfMembers;

        this.taskCategory = taskCategory;
        this.taskPriority = taskPriority;
        this.taskCompletionDate = taskCompletionDate;
    }

  
    // private String tasklabel; //may be multiple

    public void addMedia(TaskMediaModel mediaModel){
        this.taskMedias.add(mediaModel);
        mediaModel.setTask(this);
    }
    //

    public void addUser(UserModel userModel){
        setUser(userModel);
        userModel.setUserId(userModel.getUserId());
    }

    @PrePersist
    protected void create(){
        this.taskCreationDate = LocalDateTime.now();
    }

//
}
