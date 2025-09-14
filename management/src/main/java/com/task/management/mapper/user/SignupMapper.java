package com.task.management.mapper.user;

import java.util.Date;

import org.springframework.stereotype.Component;

import com.task.management.dto.user.SignupDto;
import com.task.management.model.user.UserModel;

@Component
public class SignupMapper {
    
    //to entity
    public UserModel toEntity(SignupDto signupDto){
        UserModel user = new UserModel();
        //for generating unique userid
        String uid = signupDto.getUsername() + new Date().hashCode();

        user.setUserId(uid);
        user.setUsername(signupDto.getUsername());
        user.setPassword(signupDto.getPassword());
        user.setPhone(signupDto.getPhone());
        user.setName(signupDto.getName());
        user.setEmail(signupDto.getEmail());
        return user;
    }
}
