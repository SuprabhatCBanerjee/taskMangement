package com.task.management.controller.secured;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.chat.MessageBoxDto;
import com.task.management.model.task.UserIdRequest;
import com.task.management.service.messaging.ChatService;

@RestController
@RequestMapping("/public")
@CrossOrigin
public class ChatController {

    private final ChatService service;

    public ChatController(ChatService service) {
        this.service = service;
    }

    @PostMapping("/send-chat")
    public ResponseEntity<Boolean> sendChat(@RequestBody MessageBoxDto messageBoxDto) {
        return ResponseEntity.ok(service.sendChat(messageBoxDto));
    }

    @PostMapping("/get-chat")
    public ResponseEntity<List<MessageBoxDto>> getChat(@RequestBody UserIdRequest userId) {
        return ResponseEntity.ok(service.getChat(userId));
    }
}
