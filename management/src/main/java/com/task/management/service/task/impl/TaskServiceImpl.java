package com.task.management.service.task.impl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.dto.task.TaskDto;
import com.task.management.mapper.UserMapper;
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
public class TaskServiceImpl implements TaskService{

    private final TaskMapper taskMapper = new TaskMapper();

    private final UserMapper userMapper = new UserMapper();

    private final TaskCommentMapper commentMapper = new TaskCommentMapper();

    @Autowired
    private TaskRepository taskRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private TaskCommentRepository commentRepository;
    
    //for creating new task
    public boolean createTask(TaskDto taskDto){
        //
        try {
            String username = SecurityContextHolder.getContext().getAuthentication().getName();
            UserModel user = userRepository.findByUsername(username);
            TaskModel task = taskMapper.toEntity(taskDto);
            task.addUser(user);
            this.taskRepository.save(task);
            return true;
        } catch (Exception e) {
            System.out.println("unable to create task: " + e.getMessage());
            return false;
        }
    }

    @Override
    public TaskDto getTaskById(String taskId) {
        TaskDto result = null;
        try {
            TaskModel task = this.taskRepository.findByTaskId(taskId);
            result = this.taskMapper.toDto(task);
            return result;
        } catch (Exception e) {
            System.out.println("unable to get task (service): " + e.getMessage());
            return result;
        }
    }

    @Override
    public boolean doComment(TaskCommentDto taskCommentDto) {
        try {
            UserModel user = getUser();
            TaskModel task = this.taskRepository.findByTaskId(taskCommentDto.getTaskId());
            TaskCommentModel commentModel = this.commentMapper.toEntity(taskCommentDto);
            
            commentModel.setTask(task);
            commentModel.setUser(user);
            this.commentRepository.save(commentModel);
            return true;
        } catch (Exception e) {
            System.out.println("unable to do comment(service): " + e.getMessage());
            return false;
        }
    }


    //    
    @Override
    public boolean updateTask(TaskDto taskDto, String taskId) {
        try {
            TaskModel task = taskMapper.toEntity(taskDto);
            task.setTaskId(taskId);
            this.taskRepository.save(task);
            return true;
        } catch (Exception e) {
            System.out.println("unable to update task(service): " + e.getMessage());
            return false;
        }
    }

    

    @Override
    public boolean deleteTask(String taskId) {
        try {
            this.taskRepository.deleteByTaskId(taskId);
            return true;
        } catch (Exception e) {
            System.out.println("unable to delete task(service): " + e.getLocalizedMessage());
            return false;
        }
    }


    

    @Override
    public List<TaskDto> getAllTask() {
        try {
            List<TaskModel> tasks = taskRepository.findByUser(getUser());
            List<TaskDto> result = new ArrayList<>();
            tasks.forEach(task -> result.add(taskMapper.toDto(task)));
            return result;
        } catch (Exception e) {
            System.out.println("unable to get all task by user(service): " + e.getMessage());
            return null;
        }
    }

    

    @Override
    public boolean draftTask(TaskDto taskDto) {
        boolean flag = false;
        try {
            TaskModel task = taskMapper.toEntity(taskDto);
            task.setTaskStatus(TaskStatusEnum.DRAFT);
            task.setUser(getUser());
            taskRepository.save(task);
            return flag;
        } catch (Exception e) {
            return flag;
        }
    }

    private UserModel getUser(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserModel user = userRepository.findByUsername(username);
        return user;
    }

    

}
