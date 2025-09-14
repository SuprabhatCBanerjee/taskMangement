package com.task.management.service.user;

import com.task.management.dto.user.SignupDto;
import com.task.management.dto.user.UserDto;


public interface UserService {
    //
    public boolean registerUser(SignupDto signupDto);

    //
    public boolean updateAccount(UserDto userDto, long id);
} 
