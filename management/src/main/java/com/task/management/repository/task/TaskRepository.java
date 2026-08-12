package com.task.management.repository.task;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.task.TaskModel;
import com.task.management.model.user.UserModel;
import java.util.List;



public interface TaskRepository  extends JpaRepository<TaskModel, Long>{
    //database logic goes here
    TaskModel findByTaskId(String taskId);

    void deleteByTaskId(String taskId);
    
    List<TaskModel> findByUser(UserModel user);

}
