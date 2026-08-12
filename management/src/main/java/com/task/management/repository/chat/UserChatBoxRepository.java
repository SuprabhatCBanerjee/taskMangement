package com.task.management.repository.chat;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.messaging.UserChatBox;

public interface UserChatBoxRepository extends JpaRepository<UserChatBox, Long>{

}
