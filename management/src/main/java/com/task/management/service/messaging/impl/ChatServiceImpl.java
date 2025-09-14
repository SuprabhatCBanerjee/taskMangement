package com.task.management.service.messaging.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.task.management.dto.chat.MessageBoxDto;
import com.task.management.mapper.chat.MessageBoxMapper;
import com.task.management.model.messaging.ChatBoxModel;
import com.task.management.model.messaging.MessageBoxModel;
import com.task.management.model.messaging.MessageStatusModel;
import com.task.management.model.messaging.UserChatBox;
import com.task.management.model.task.UserIdRequest;
import com.task.management.model.user.UserModel;
import com.task.management.repository.chat.ChatBoxRepository;
import com.task.management.repository.chat.MessageBoxRepository;
import com.task.management.repository.chat.MessageStatusRepository;
import com.task.management.repository.chat.UserChatBoxRepository;
import com.task.management.repository.user.UserRepository;
import com.task.management.service.messaging.ChatService;

@Service
public class ChatServiceImpl implements ChatService{

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private ChatBoxRepository chatBoxRepository;

    @Autowired
    private UserChatBoxRepository userChatBoxRepository;

    @Autowired
    private MessageBoxRepository messageBoxRepository;

    @Autowired
    private MessageStatusRepository messageStatusRepository;

    //
    private final MessageBoxMapper messageBoxMapper = new MessageBoxMapper();


    @Override
    public boolean sendChat(MessageBoxDto dto) {
       try {
           
           ChatBoxModel box = createChatRoom(getUser(), dto.getRecipientId());
           //
           if (box != null) {
                //
                try {
                    MessageBoxModel message = new MessageBoxModel();
                    message.setChatBoxModel(box);
                    message.setUser(getUser());
                    message.setContent(dto.getContent());
                    messageBoxRepository.save(message);
                } catch (Exception e) {
                    System.out.println("unable to save message to database(service): " + e.getMessage());
                }
                //
           } 
            return true;
       } catch (Exception e) {
            return false;
       }
    }

    //

    


    // creating chatbox for two user.
    //                                      sender          receiver
    private ChatBoxModel createChatRoom(UserModel sender, String userId){

        return chatBoxRepository.findChatBox(getUser().getUserId(), userId)
        .orElseGet(() -> {
            ChatBoxModel box = new ChatBoxModel();
            box = chatBoxRepository.save(box);

            UserModel recipient = this.userRepository.findByUserId(userId);

            //sender
            UserChatBox userChatBox1 = new UserChatBox();
            userChatBox1.setChatBoxModel(box);
            userChatBox1.setUser(sender);

            //recipient
            UserChatBox userChatBox2 = new UserChatBox();
            userChatBox2.setChatBoxModel(box);
            userChatBox2.setUser(recipient);

            userChatBoxRepository.save(userChatBox1);
            userChatBoxRepository.save(userChatBox2);
            
            return box;
        });

    }

    @Override
    public List<MessageBoxDto> getChat(UserIdRequest userId) {
        //
        List<MessageBoxDto> result = new ArrayList<>();

        try {
            String uid = userId.getUserId();
           
            Optional<ChatBoxModel> cBox = this.chatBoxRepository.findChatBox(getUser().getUserId(), uid);
            List<MessageBoxModel> messages = this.messageBoxRepository.findByChatBoxModel(cBox.get());
            
            MessageStatusModel messageStatus = new MessageStatusModel();
            messageStatus.setUser(getUser());

            MessageBoxModel lastMessage = messages.getLast();
            messageStatus.setMessageBoxModel(lastMessage);

            MessageStatusModel updatedStatus = this.messageStatusRepository.findByMessageBoxModel(lastMessage);

            messages.forEach(message -> result.add(this.messageBoxMapper.toDto(message)));

            if (lastMessage.getUser().getUserId() != getUser().getUserId()) {
                if(updatedStatus == null){
                    this.messageStatusRepository.save(messageStatus);
                }
            }    
            
            return result;
        } catch (Exception e) {
            System.out.println("unable fetch chats(service): " + e.getMessage());
            return result;
        }
    }

    //
    UserModel getUser(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        UserModel user = userRepository.findByUsername(username);
        return user;
    }


    
}
