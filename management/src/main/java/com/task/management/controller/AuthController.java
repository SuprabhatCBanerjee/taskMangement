package com.task.management.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.task.management.service.TokenBlacklistService;
import com.task.management.service.TokenService;
import com.task.management.repository.user.UserRepository;

import jakarta.servlet.http.HttpServletRequest;


@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {
    
    @GetMapping("/t1")
    public String test() {
        return "working";
    }
      
    
    @Autowired
    private TokenBlacklistService tokenBlacklistService;

    @Autowired
    private TokenService tokenService;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/logout")
    public ResponseEntity<?> logout(HttpServletRequest request) {
        String token = extractJwtFromRequest(request);
        if (token != null) {
            tokenBlacklistService.blacklistToken(token);
            if (request.getUserPrincipal() != null) {
                var user = userRepository.findByUsername(request.getUserPrincipal().getName());
                if (user != null) tokenService.deleteToken(user.getUserId());
            }
        }
        return ResponseEntity.ok().build();
    }

    private String extractJwtFromRequest(HttpServletRequest request) {
        String bearerToken = request.getHeader("Authorization");
        if (StringUtils.hasText(bearerToken) && bearerToken.startsWith("Bearer ")) {
            return bearerToken.substring(7);
        }
        return null;
    }
}
