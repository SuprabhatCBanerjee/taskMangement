package com.task.management.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.task.management.service.LoginDetailsService;

@Configuration
public class MyConfig {

    //
    @Autowired
    private LoginDetailsService loginDetailsService;


    //
    // @Bean
    // public UserDetailsService userDetailsService(){
        // UserDetails userDetails = User
        //                             .builder()
        //                             .username("root")
        //                             .password(passwordEncoder().encode("admin")).roles("ADMIN")
        //                             .build();

        // UserDetails userDetails = null;

        // return new InMemoryUserDetailsManager(userDetails);
        // return null;
    // }

    //
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    //
    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration builder) throws Exception{
        return builder.getAuthenticationManager();
    }
    
}

