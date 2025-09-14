package com.task.management.service.user.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.task.management.dto.user.SignupDto;
import com.task.management.dto.user.UserDto;
import com.task.management.mapper.UserMapper;
import com.task.management.mapper.user.SignupMapper;
import com.task.management.model.user.UserModel;
import com.task.management.repository.user.UserRepository;
import com.task.management.service.user.UserService;

@Service
public class UserServiceImpl implements UserService{

    //
    @Autowired
    private UserRepository userRepository;

    private final SignupMapper signupMapper = new SignupMapper();
    private final UserMapper userMapper = new UserMapper();

    @Override
    public boolean registerUser(SignupDto signupDto) {

        boolean flag = false;

        try {
            UserModel user = signupMapper.toEntity(signupDto);
            boolean isUserExist = userRepository.existsByUsername(signupDto.getUsername());
            //
            if (isUserExist) {
                System.out.println("username exists: "+ signupDto.getUsername());
                flag = false;
            }else{
                userRepository.save(user);
                flag = true;
            }
            //
            return flag;
        } catch (Exception e) {
            System.out.println("unable register user (service): " + e.getMessage());
            return flag;
        }
   }

    @Override
    public boolean updateAccount(UserDto userDto, long id) {
        try {
            UserModel user = userMapper.toEntity(userDto);
            user.setId(id);
            this.userRepository.save(user);
            return true;
        } catch (Exception e) {
            System.out.println("unable to update account (service): " + e.getLocalizedMessage());
            return false;
        }
    }

   //
   
    
}
