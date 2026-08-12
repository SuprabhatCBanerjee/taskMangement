package com.task.management.repository.chat;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.messaging.MessageBoxModel;
import com.task.management.model.user.UserModel;
import java.util.List;
import com.task.management.model.messaging.ChatBoxModel;


public interface MessageBoxRepository extends JpaRepository<MessageBoxModel, Long>{
    
    List<MessageBoxModel> findByUserAndChatBoxModel(UserModel user, ChatBoxModel chatBoxModel);

    List<MessageBoxModel> findByChatBoxModel(ChatBoxModel chatBoxModel);
}
