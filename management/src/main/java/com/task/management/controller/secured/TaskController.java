package com.task.management.controller.secured;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.dto.task.TaskDto;
import com.task.management.dto.task.TaskMediaDto;
import com.task.management.service.task.TaskService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;



@RestController
@RequestMapping("/auth")
@CrossOrigin
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService){
      this.taskService = taskService;
    }
    

    //for creating task
    @PostMapping("/create-task")
    public ResponseEntity<Boolean> createTask(@RequestBody TaskDto taskDto) {
      boolean flag = false;
      try {
        TaskDto task = new TaskDto();
        task.setTaskTitle("new task");
        task.setTaskDescription("lorem ipsum dolor");

        List<TaskMediaDto> medias = new ArrayList<>();
        TaskMediaDto m1 = new TaskMediaDto();
        m1.setMediaName("media1");

        TaskMediaDto m2 = new TaskMediaDto();
        m2.setMediaName("media2");

        medias.add(m1);
        medias.add(m2);
        if (this.taskService.createTask(taskDto)) {
          flag = true;
        }
        return new ResponseEntity<>(flag, HttpStatus.OK);
      } catch (Exception e) {
        e.printStackTrace();
        return new ResponseEntity<>(flag, HttpStatus.INTERNAL_SERVER_ERROR);
      }
    }

    @GetMapping("/get-task/{tid}")
    public ResponseEntity<TaskDto> getTaskById(@PathVariable("tid") String t_id) {
      TaskDto result = null;  
      try {
          result = this.taskService.getTaskById(t_id);
          return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
          e.printStackTrace();
          return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    //
    @PostMapping("/do_comment")
    public ResponseEntity<Boolean> doComment(@RequestBody TaskCommentDto commentDto) {
        boolean flag = false;
        try {
          if (this.taskService.doComment(commentDto)) {
            flag = true;
          }
          return new ResponseEntity<>(flag, HttpStatus.OK);
        } catch (Exception e) {
          return new ResponseEntity<>(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }

    @GetMapping("/get_all_task")
    public ResponseEntity<List<TaskDto>> getAllTask() {
        try {
          List<TaskDto> taskList = this.taskService.getAllTask();
          return new ResponseEntity<>(taskList, HttpStatus.OK);
        } catch (Exception e) {
          System.out.println("unable to fetch task: " + e.getMessage());
          return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
       
 
    

}
