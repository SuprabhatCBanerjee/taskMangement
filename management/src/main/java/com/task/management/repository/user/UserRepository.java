package com.task.management.repository.user;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.user.UserModel;

import java.util.List;


public interface UserRepository extends JpaRepository<UserModel, Long>{
    UserModel findByUsername(String username);
    boolean existsByUsername(String username);
    UserModel findById(long id);

    List<UserModel> findAllByUsername(String username);

    UserModel findByUserId(String userId);


}
