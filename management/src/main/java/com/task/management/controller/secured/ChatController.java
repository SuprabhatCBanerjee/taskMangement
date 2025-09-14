package com.task.management.controller.secured;

import java.util.ArrayList;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.chat.MessageBoxDto;
import com.task.management.model.task.UserIdRequest;
import com.task.management.service.messaging.ChatService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;


@RestController
@RequestMapping("/public")
@CrossOrigin
public class ChatController {
    
    @Autowired
    private ChatService service;

    //for sending chat
    @PostMapping("/send-chat")
    public ResponseEntity<Boolean> sendChat(@RequestBody MessageBoxDto messageBoxDto){
        boolean flag = false;
        try {
            if (this.service.sendChat(messageBoxDto)) {
                flag = true;
            }
            return new ResponseEntity<>(flag, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("unable send chat: " + e.getMessage());
            return new ResponseEntity<>(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @PostMapping("/get-chat")
    public ResponseEntity<List<MessageBoxDto>> getChat(@RequestBody UserIdRequest userId) {
        List<MessageBoxDto> result = new ArrayList<>();
        try {
            result = this.service.getChat(userId);
            if (result == null) {
                throw new RuntimeErrorException(null);
            }
            // System.out.println(userId);
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("unable to load chats: " + e.getMessage());
           return new ResponseEntity<>(result, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
        
}
    

