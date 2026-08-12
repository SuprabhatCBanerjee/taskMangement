package com.task.management.dto.user;

import java.util.List;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class UserDto {
    private String userId;
    private String username;
    // private String password;
    private String name;
    private String email;
    private String phone;
    private String profilePic;
    private String designation;
    private String address;
    private List<String> roles;
}
