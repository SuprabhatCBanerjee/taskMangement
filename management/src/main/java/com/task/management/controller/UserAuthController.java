package com.task.management.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.model.user.UserModel;
import com.task.management.service.UserService;



@RestController
@RequestMapping("/auth")
@CrossOrigin

public class UserAuthController {
    
    @Autowired
    private UserService userService;

    //for fetching profile data
    @GetMapping("/profile/{id}")
    public ResponseEntity<UserModel> getProfile(@PathVariable("id") long id) {
        //
        UserModel user = null;
        try {
            user = this.userService.getProfile(id);
            return new ResponseEntity<>(user, HttpStatus.OK);
        } catch (Exception e) {
           return new ResponseEntity<>(user, HttpStatus.INTERNAL_SERVER_ERROR);
        }
        //
    }
    

    //for profile update
    @PutMapping("update_profile/{id}")
    public ResponseEntity<UserModel> updateProfile(@PathVariable("id") long id, @RequestBody UserModel userModel) {
        //
        try {
            this.userService.updateProfile(userModel, id);
            return new ResponseEntity<>(HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }
        //
    }
}
