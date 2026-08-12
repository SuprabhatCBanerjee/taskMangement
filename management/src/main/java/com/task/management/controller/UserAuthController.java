package com.task.management.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.model.user.UserModel;
import com.task.management.repository.user.UserRepository;
import com.task.management.service.UserService;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class UserAuthController {

    private final UserService userService;
    private final UserRepository userRepository;

    public UserAuthController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/profile/{id}")
    public ResponseEntity<UserModel> getProfile(@PathVariable long id) {
        UserModel user = userService.getProfile(id);
        return user == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(user);
    }

    @PutMapping("/update_profile/{id}")
    public ResponseEntity<Void> updateProfile(@PathVariable long id, @RequestBody UserModel userModel) {
        UserModel current = getCurrentUser();
        if (current == null || current.getId() != id) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
        }
        return userService.updateProfile(userModel, id)
                ? ResponseEntity.ok().build()
                : ResponseEntity.notFound().build();
    }

    @GetMapping("/profile")
    public ResponseEntity<UserModel> getCurrentProfile() {
        UserModel current = getCurrentUser();
        return current == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(current);
    }

    private UserModel getCurrentUser() {
        if (SecurityContextHolder.getContext().getAuthentication() == null) return null;
        return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
