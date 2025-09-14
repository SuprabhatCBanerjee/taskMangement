package com.task.management.dto.task;

import java.util.List;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
public class TaskDto {
    //
    private String taskId;
    private String taskTitle;
    private String taskDescription;
    private String userId;
    private String groupId;
    private String taskCategory;
    private String taskPriority;
    private String numberOfMembers;
    private String taskStatus;
    private String createdAt;
    private String dateOfStart;
    private String dateOfCompeletion;
    private List<TaskMediaDto> taskMedia;


}
