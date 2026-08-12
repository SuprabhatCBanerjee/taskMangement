package com.task.management.service.task.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.dto.task.TaskDto;
import com.task.management.mapper.task.TaskCommentMapper;
import com.task.management.mapper.task.TaskMapper;
import com.task.management.model.task.TaskCommentModel;
import com.task.management.model.task.TaskModel;
import com.task.management.model.task.TaskStatusEnum;
import com.task.management.model.user.UserModel;
import com.task.management.repository.task.TaskCommentRepository;
import com.task.management.repository.task.TaskRepository;
import com.task.management.repository.user.UserRepository;
import com.task.management.service.task.TaskService;

@Service
public class TaskServiceImpl implements TaskService {

    private final TaskMapper taskMapper = new TaskMapper();
    private final TaskCommentMapper commentMapper = new TaskCommentMapper();

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskCommentRepository commentRepository;

    @Override
    @Transactional
    public boolean createTask(TaskDto taskDto) {
        try {
            UserModel user = getUser();
            if (user == null || taskDto == null) return false;
            TaskModel task = taskMapper.toEntity(taskDto);
            task.addUser(user);
            if (task.getTaskStatus() == null) task.setTaskStatus(TaskStatusEnum.DONE);
            taskRepository.save(task);
            return true;
        } catch (Exception e) {
            System.out.println("unable to create task: " + e.getMessage());
            return false;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public TaskDto getTaskById(String taskId) {
        try {
            TaskModel task = taskRepository.findByTaskId(taskId);
            if (task == null || !isOwner(task)) return null;
            return taskMapper.toDto(task);
        } catch (Exception e) {
            System.out.println("unable to get task: " + e.getMessage());
            return null;
        }
    }

    @Override
    @Transactional
    public boolean doComment(TaskCommentDto dto) {
        try {
            UserModel user = getUser();
            TaskModel task = taskRepository.findByTaskId(dto.getTaskId());
            if (user == null || task == null || !isOwner(task) || dto.getComment() == null || dto.getComment().isBlank()) {
                return false;
            }
            TaskCommentModel comment = commentMapper.toEntity(dto);
            comment.setTask(task);
            comment.setUser(user);
            commentRepository.save(comment);
            return true;
        } catch (Exception e) {
            System.out.println("unable to do comment: " + e.getMessage());
            return false;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskCommentDto> getComments(String taskId) {
        TaskModel task = taskRepository.findByTaskId(taskId);
        if (task == null || !isOwner(task)) return new ArrayList<>();
        List<TaskCommentDto> result = new ArrayList<>();
        for (TaskCommentModel comment : commentRepository.findByTask_TaskIdOrderByIdAsc(taskId)) {
            result.add(commentMapper.toDto(comment));
        }
        return result;
    }

    @Override
    @Transactional
    public boolean updateTask(TaskDto taskDto, String taskId) {
        try {
            TaskModel task = taskRepository.findByTaskId(taskId);
            if (task == null || !isOwner(task)) return false;
            taskMapper.apply(task, taskDto);
            taskRepository.save(task);
            return true;
        } catch (Exception e) {
            System.out.println("unable to update task: " + e.getMessage());
            return false;
        }
    }

    @Override
    @Transactional
    public boolean deleteTask(String taskId) {
        try {
            TaskModel task = taskRepository.findByTaskId(taskId);
            if (task == null || !isOwner(task)) return false;
            taskRepository.delete(task);
            return true;
        } catch (Exception e) {
            System.out.println("unable to delete task: " + e.getMessage());
            return false;
        }
    }

    @Override
    @Transactional(readOnly = true)
    public List<TaskDto> getAllTask() {
        List<TaskDto> result = new ArrayList<>();
        try {
            for (TaskModel task : taskRepository.findByUser(getUser())) {
                result.add(taskMapper.toDto(task));
            }
        } catch (Exception e) {
            System.out.println("unable to get all task: " + e.getMessage());
        }
        return result;
    }

    @Override
    @Transactional
    public boolean draftTask(TaskDto taskDto) {
        try {
            UserModel user = getUser();
            if (user == null || taskDto == null) return false;
            TaskModel task = taskMapper.toEntity(taskDto);
            task.setTaskStatus(TaskStatusEnum.DRAFT);
            task.setUser(user);
            taskRepository.save(task);
            return true;
        } catch (Exception e) {
            System.out.println("unable to save draft: " + e.getMessage());
            return false;
        }
    }

    private boolean isOwner(TaskModel task) {
        UserModel current = getUser();
        return current != null && task.getUser() != null && current.getUserId().equals(task.getUser().getUserId());
    }

    private UserModel getUser() {
        if (SecurityContextHolder.getContext().getAuthentication() == null) return null;
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByUsername(username);
    }
}
