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

    public boolean registration(UserModel userModel) {
        try {
            userModel.setPassword(passwordEncoder.encode(userModel.getPassword()));
            userRepo.save(userModel);
            return true;
        } catch (Exception e) {
            System.out.println("Unable to register: " + e.getMessage());
            return false;
        }
    }

    public boolean updateProfile(UserModel incoming, long id) {
        try {
            UserModel existing = userRepo.findById(id);
            if (existing == null) return false;

            existing.setUsername(incoming.getUsername());
            existing.setName(incoming.getName());
            existing.setEmail(incoming.getEmail());
            existing.setPhone(incoming.getPhone());
            existing.setUserPic(incoming.getUserPic());
            existing.setDesignation(incoming.getDesignation());
            existing.setAddress(incoming.getAddress());
            userRepo.save(existing);
            return true;
        } catch (Exception e) {
            System.out.println("Unable to update profile: " + e.getMessage());
            return false;
        }
    }

    public UserModel getProfile(long id) {
        return userRepo.findById(id);
    }

    public UserModel getUser(String username) {
        return userRepo.findByUsername(username);
    }

    public long getUserId(String username) {
        return userRepo.findByUsername(username).getId();
    }

    public String getUid(String username) {
        return userRepo.findByUsername(username).getUserId();
    }
}
