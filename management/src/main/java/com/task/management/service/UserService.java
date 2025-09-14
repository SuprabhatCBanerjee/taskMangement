package com.task.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.task.management.model.user.UserModel;
import com.task.management.repository.user.UserRepository;

@Component
public class UserService {
    
    @Autowired
    private UserRepository userRepo;

    @Autowired
    private PasswordEncoder passwordEncoder;

    //for registration
    public boolean registration(UserModel userModel){
        try {
            userModel.setPassword(passwordEncoder.encode(userModel.getPassword()));
            this.userRepo.save(userModel); 
            return true;
        } catch (Exception e) {
            System.out.println("Unable to register : " + e.getMessage());
            return false;
        }
    }



    //for profile update
    public boolean updateProfile(UserModel userModel, long id){
        try {
            userModel.setId(id);
            this.userRepo.save(userModel);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    //for getting profile
    public UserModel getProfile(long id){
        try {
            return this.userRepo.findById(id);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public UserModel getUser(String username){
        return this.userRepo.findByUsername(username);
    }

    public long getUserId(String username){
        return this.userRepo.findByUsername(username).getId();
    }


    public String getUid(String username){
        return this.userRepo.findByUsername(username).getUserId();
    }

    
}
