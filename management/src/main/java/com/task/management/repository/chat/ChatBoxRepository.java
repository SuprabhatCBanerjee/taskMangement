package com.task.management.repository.chat;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.task.management.model.messaging.ChatBoxModel;
import java.util.List;


public interface ChatBoxRepository extends JpaRepository<ChatBoxModel, Long>{


  @Query(value = """
    SELECT cb.* FROM chat_box cb
    WHERE cb.id IN (
    SELECT chat_box_id FROM user_chat_box
    WHERE user_id IN (:send, :receive)
    GROUP BY chat_box_id HAVING COUNT(*) = 2)
    AND cb.is_group = false
        """, nativeQuery=true)
  Optional<ChatBoxModel> findChatBox(@Param("send") String sender, @Param("receive") String receiver);
                        

  List<ChatBoxModel> findById(long id);

}
