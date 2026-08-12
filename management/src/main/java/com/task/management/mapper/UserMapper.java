package com.task.management.mapper;

// import java.util.List;

import org.springframework.stereotype.Component;

import com.task.management.dto.user.UserDto;
import com.task.management.model.user.UserModel;

@Component
public class UserMapper {
    //
    //to Entity
    public UserModel toEntity(UserDto userDto){
        UserModel user = new UserModel();
        user.setUserId(userDto.getUserId());
        user.setUsername(userDto.getUsername());
        // user.setPassword(userDto.getPassword());
        user.setName(userDto.getName());
        user.setPhone(userDto.getPhone());
        user.setEmail(userDto.getEmail());
        user.setAddress(userDto.getAddress());
        user.setUserPic(userDto.getProfilePic());
        user.setDesignation(userDto.getDesignation());
        return user;
    }

    //to dto
    public UserDto toDto(UserModel userModel){
        UserDto dto = new UserDto();
        dto.setUserId(userModel.getUserId());
        dto.setUsername(userModel.getUsername());
        dto.setName(userModel.getName());
        dto.setPhone(userModel.getPhone());
        dto.setEmail(userModel.getEmail());
        dto.setAddress(userModel.getAddress());
        dto.setProfilePic(userModel.getUserPic());
        dto.setDesignation(userModel.getDesignation());
        dto.setRoles(null);
        return dto;
    }
}
