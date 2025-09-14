package com.task.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.task.management.model.TokenModel;
import com.task.management.repository.TokenRepository;

@Component
public class TokenService {

    @Autowired
    private TokenRepository tokenRepo;


    public void saveToken(String userId, String token){
        // this.tokenRepo.save(new TokenModel(userId, token));
    }

    public TokenModel getToken(String userId){
        return this.tokenRepo.findByUserId(userId);
    }

    public void deleteToken(String userId){
        this.tokenRepo.deleteByUserId(userId);
    }

    
}
