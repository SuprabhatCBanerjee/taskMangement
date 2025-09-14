package com.task.management.controller.secured;

import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.chat.UserFriendDto;
import com.task.management.model.task.UserIdRequest;
import com.task.management.service.user.UserFriendRelationService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/public")
@CrossOrigin
public class FriendController {
    
    @Autowired
    private UserFriendRelationService service;

    @PostMapping("/add-member")
    public ResponseEntity<Boolean> a(@RequestBody UserIdRequest userIdRequest) {
        boolean flag = false;
        try {
            if (this.service.addMember(userIdRequest)) {
                flag = true;
            }
            return new ResponseEntity<>(flag, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("unable to add friend" + e.getMessage());
            return new ResponseEntity<>(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }


    @GetMapping("/get-members")
    public ResponseEntity<Set<UserFriendDto>> getMembers() {
        try {
            Set<UserFriendDto> result = this.service.getMembers();
            return new ResponseEntity<>(result, HttpStatus.OK);
        } catch (Exception e) {
            System.out.println("unable to fetch members: " + e.getMessage());
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
    

}
