package com.task.management.service.task;

import java.util.List;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.dto.task.TaskDto;

public interface TaskService {
    boolean createTask(TaskDto taskDto);
    TaskDto getTaskById(String taskId);
    List<TaskDto> getAllTask();
    boolean updateTask(TaskDto taskDto, String taskId);
    boolean deleteTask(String taskId);
    boolean doComment(TaskCommentDto taskCommentDto);
    List<TaskCommentDto> getComments(String taskId);
    boolean draftTask(TaskDto taskDto);
}
