package com.task.management.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import com.task.management.model.TokenModel;


public interface TokenRepository extends CrudRepository<TokenModel, Long>{

    TokenModel findByUserId(String userId);

    @Query(value="DELETE FROM tokenBox WHERE userId = :uid",nativeQuery=true)
    void deleteByUserId(@Param("uid") String userId);

    
} 