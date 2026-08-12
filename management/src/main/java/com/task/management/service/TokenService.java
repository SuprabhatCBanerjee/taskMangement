package com.task.management.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.task.management.model.TokenModel;
import com.task.management.repository.TokenRepository;

@Component
public class TokenService {

    @Autowired
    private TokenRepository tokenRepo;

    public void saveToken(long userBaseId, String userId, String token, String username) {
        TokenModel existing = tokenRepo.findByUserId(userId);
        if (existing != null) {
            existing.setToken(token);
            existing.setUsername(username);
            existing.setUserBaseId(userBaseId);
            tokenRepo.save(existing);
        } else {
            tokenRepo.save(new TokenModel(userBaseId, userId, token, username));
        }
    }

    public TokenModel getToken(String userId) {
        return tokenRepo.findByUserId(userId);
    }

    public void deleteToken(String userId) {
        tokenRepo.deleteByUserId(userId);
    }
}
