package com.task.management.controller.secured;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.model.notification.NotificationModel;
import com.task.management.service.notification.NotificationService;

@RestController
@RequestMapping("/auth/notifications")
@CrossOrigin
public class NotificationController {

    private final NotificationService service;

    public NotificationController(NotificationService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<NotificationModel>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/unread")
    public ResponseEntity<List<NotificationModel>> getUnread() {
        return ResponseEntity.ok(service.getUnread());
    }

    @PostMapping("/{id}/read")
    public ResponseEntity<Boolean> markRead(@PathVariable long id) {
        return ResponseEntity.ok(service.markRead(id));
    }

    @PostMapping("/read-all")
    public ResponseEntity<Integer> markAllRead() {
        return ResponseEntity.ok(service.markAllRead());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable long id) {
        return ResponseEntity.ok(service.delete(id));
    }
}
