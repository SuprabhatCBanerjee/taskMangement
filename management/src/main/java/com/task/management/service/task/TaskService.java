package com.task.management.service.task;

import java.util.List;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.dto.task.TaskDto;

public interface TaskService {

    public boolean createTask(TaskDto taskDto);

    public TaskDto getTaskById(String taskId);

    public List<TaskDto> getAllTask();

    public boolean updateTask(TaskDto taskDto, String taskId);

    public boolean deleteTask(String taskId);

    public boolean doComment(TaskCommentDto taskCommentDto);
    
    public boolean draftTask(TaskDto taskDto);
} 


/*
 * 
 * 
    @PrePersist @PreUpdate
    private void validateTaskPersisted() {
        if (this.task != null && this.task.getId() == null) {
            throw new IllegalStateException("TaskModel must be persisted before saving comment");
        }
    }
 */
