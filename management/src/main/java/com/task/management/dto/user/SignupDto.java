package com.task.management.dto.user;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

public class SignupDto {
    private String username;
    private String password;
    private String phone;
    private String name;
    private String email;
}
