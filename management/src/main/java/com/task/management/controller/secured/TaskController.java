package com.task.management.controller.secured;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.task.TaskCommentDto;
import com.task.management.dto.task.TaskDto;
import com.task.management.service.task.TaskService;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class TaskController {

    private final TaskService taskService;

    public TaskController(TaskService taskService) {
        this.taskService = taskService;
    }

    @PostMapping("/create-task")
    public ResponseEntity<Boolean> createTask(@RequestBody TaskDto taskDto) {
        return ResponseEntity.ok(taskService.createTask(taskDto));
    }

    @GetMapping("/get-task/{tid}")
    public ResponseEntity<TaskDto> getTaskById(@PathVariable("tid") String taskId) {
        TaskDto result = taskService.getTaskById(taskId);
        return result == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(result);
    }

    @GetMapping("/get_all_task")
    public ResponseEntity<List<TaskDto>> getAllTask() {
        return ResponseEntity.ok(taskService.getAllTask());
    }

    @PutMapping("/update-task/{taskId}")
    public ResponseEntity<Boolean> updateTask(@PathVariable String taskId, @RequestBody TaskDto taskDto) {
        boolean updated = taskService.updateTask(taskDto, taskId);
        return updated ? ResponseEntity.ok(true) : ResponseEntity.status(HttpStatus.NOT_FOUND).body(false);
    }

    @DeleteMapping("/delete-task/{taskId}")
    public ResponseEntity<Boolean> deleteTask(@PathVariable String taskId) {
        boolean deleted = taskService.deleteTask(taskId);
        return deleted ? ResponseEntity.ok(true) : ResponseEntity.status(HttpStatus.NOT_FOUND).body(false);
    }

    @PostMapping("/draft-task")
    public ResponseEntity<Boolean> draftTask(@RequestBody TaskDto taskDto) {
        return ResponseEntity.ok(taskService.draftTask(taskDto));
    }

    @PostMapping("/do_comment")
    public ResponseEntity<Boolean> doComment(@RequestBody TaskCommentDto commentDto) {
        return ResponseEntity.ok(taskService.doComment(commentDto));
    }

    @GetMapping("/get-comments/{taskId}")
    public ResponseEntity<List<TaskCommentDto>> getComments(@PathVariable String taskId) {
        TaskDto task = taskService.getTaskById(taskId);
        if (task == null) return ResponseEntity.notFound().build();
        return ResponseEntity.ok(taskService.getComments(taskId));
    }
}
