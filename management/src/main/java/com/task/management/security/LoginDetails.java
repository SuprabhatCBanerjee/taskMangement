package com.task.management.security;

import java.util.Collection;
import java.util.HashSet;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.task.management.model.user.UserModel;

public class LoginDetails implements UserDetails{

    private UserModel userModel;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        //
        HashSet<SimpleGrantedAuthority> set = new HashSet<>();
        // set.add(new SimpleGrantedAuthority(this.userModel.getRole()));
        return set;
        //
    }

    public LoginDetails(UserModel userModel){
        this.userModel = userModel;
    }

    @Override
    public String getUsername() {
        return userModel.getUsername();
    }

    @Override
    public String getPassword() {
        return null;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;    
    }
    
}
