package com.task.management.controller.unsecured;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.dto.user.SignupDto;
import com.task.management.service.user.UserService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/public")
@CrossOrigin
public class PublicController {
    
    //for user registration
    private final UserService userService;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public PublicController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/signup")
    public ResponseEntity<Boolean> signUp(@RequestBody SignupDto signupDto) {
        boolean flag = false;
        try {
            signupDto.setPassword(passwordEncoder.encode(signupDto.getPassword()));
            if (userService.registerUser(signupDto)) {
                flag = true;
            }
            return new ResponseEntity<Boolean>(flag, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<Boolean>(flag, HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    
}
