package com.task.management.repository;

import org.springframework.data.repository.CrudRepository;

import com.task.management.model.TokenModel;

public interface TokenRepository extends CrudRepository<TokenModel, Long> {
    TokenModel findByUserId(String userId);
    void deleteByUserId(String userId);
}
