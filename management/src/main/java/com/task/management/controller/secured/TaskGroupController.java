package com.task.management.controller.secured;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.model.task.TaskGroupModel;
import com.task.management.model.task.UserIdRequest;
import com.task.management.model.task.UserTaskGroup;
import com.task.management.service.taskgroup.TaskGroupService;

@RestController
@RequestMapping("/auth/task-groups")
@CrossOrigin
public class TaskGroupController {

    private final TaskGroupService service;

    public TaskGroupController(TaskGroupService service) {
        this.service = service;
    }

    @PostMapping("/task/{taskId}")
    public ResponseEntity<TaskGroupModel> create(@PathVariable String taskId) {
        TaskGroupModel group = service.create(taskId);
        return group == null ? ResponseEntity.status(HttpStatus.NOT_FOUND).build() : ResponseEntity.ok(group);
    }

    @GetMapping("/task/{taskId}")
    public ResponseEntity<TaskGroupModel> get(@PathVariable String taskId) {
        TaskGroupModel group = service.get(taskId);
        return group == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(group);
    }

    @PostMapping("/{groupId}/members")
    public ResponseEntity<Boolean> addMember(@PathVariable long groupId, @RequestBody UserIdRequest request) {
        return ResponseEntity.ok(service.addMember(groupId, request));
    }

    @GetMapping("/{groupId}/members")
    public ResponseEntity<List<UserTaskGroup>> getMembers(@PathVariable long groupId) {
        return ResponseEntity.ok(service.getMembers(groupId));
    }
}
