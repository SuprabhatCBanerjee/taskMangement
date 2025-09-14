package com.task.management.repository.chat;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.messaging.MessageBoxModel;
import com.task.management.model.messaging.MessageStatusModel;
// import java.util.Optional;


public interface MessageStatusRepository extends JpaRepository<MessageStatusModel, Long>{
    
    MessageStatusModel findByMessageBoxModel(MessageBoxModel messageBoxModel);
}
