package com.task.management.controller.secured;

import java.util.Set;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.chat.UserFriendDto;
import com.task.management.model.task.UserIdRequest;
import com.task.management.service.user.UserFriendRelationService;

@RestController
@RequestMapping("/public")
@CrossOrigin
public class FriendController {

    private final UserFriendRelationService service;

    public FriendController(UserFriendRelationService service) {
        this.service = service;
    }

    @PostMapping("/add-member")
    public ResponseEntity<Boolean> addMember(@RequestBody UserIdRequest userIdRequest) {
        return ResponseEntity.ok(service.addMember(userIdRequest));
    }

    @GetMapping("/get-members")
    public ResponseEntity<Set<UserFriendDto>> getMembers() {
        return ResponseEntity.ok(service.getMembers());
    }
}
