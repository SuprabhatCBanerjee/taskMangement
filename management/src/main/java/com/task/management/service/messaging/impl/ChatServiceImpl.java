package com.task.management.service.messaging.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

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
import com.task.management.model.notification.NotificationTypeEnum;
import com.task.management.service.notification.NotificationService;

@Service
public class ChatServiceImpl implements ChatService {

    @Autowired private UserRepository userRepository;
    @Autowired private ChatBoxRepository chatBoxRepository;
    @Autowired private UserChatBoxRepository userChatBoxRepository;
    @Autowired private MessageBoxRepository messageBoxRepository;
    @Autowired private MessageStatusRepository messageStatusRepository;
    @Autowired private NotificationService notificationService;

    private final MessageBoxMapper messageBoxMapper = new MessageBoxMapper();

    @Override
    @Transactional
    public boolean sendChat(MessageBoxDto dto) {
        try {
            UserModel sender = getUser();
            UserModel recipient = userRepository.findByUserId(dto.getRecipientId());
            if (sender == null || recipient == null || dto.getContent() == null || dto.getContent().isBlank()) return false;
            if (sender.getUserId().equals(recipient.getUserId())) return false;

            ChatBoxModel box = createChatRoom(sender, recipient);
            MessageBoxModel message = new MessageBoxModel();
            message.setChatBoxModel(box);
            message.setUser(sender);
            message.setContent(dto.getContent());
            messageBoxRepository.save(message);
            notificationService.create(sender, recipient, "New message from " + sender.getName(), NotificationTypeEnum.MESSAGE);
            return true;
        } catch (Exception e) {
            System.out.println("unable to send chat: " + e.getMessage());
            return false;
        }
    }

    private ChatBoxModel createChatRoom(UserModel sender, UserModel recipient) {
        Optional<ChatBoxModel> existing = chatBoxRepository.findChatBox(sender.getUserId(), recipient.getUserId());
        if (existing.isPresent()) return existing.get();

        ChatBoxModel box = new ChatBoxModel();
        box.setChatBoxName(sender.getUserId() + "-" + recipient.getUserId());
        box.setIsGroup(false);
        box = chatBoxRepository.save(box);

        UserChatBox senderLink = new UserChatBox();
        senderLink.setChatBoxModel(box);
        senderLink.setUser(sender);
        senderLink.setJoinedAt(java.time.LocalDateTime.now());

        UserChatBox recipientLink = new UserChatBox();
        recipientLink.setChatBoxModel(box);
        recipientLink.setUser(recipient);
        recipientLink.setJoinedAt(java.time.LocalDateTime.now());

        userChatBoxRepository.save(senderLink);
        userChatBoxRepository.save(recipientLink);
        return box;
    }

    @Override
    @Transactional
    public List<MessageBoxDto> getChat(UserIdRequest userId) {
        List<MessageBoxDto> result = new ArrayList<>();
        try {
            UserModel current = getUser();
            UserModel other = userRepository.findByUserId(userId.getUserId());
            if (current == null || other == null) return result;

            Optional<ChatBoxModel> chatBox = chatBoxRepository.findChatBox(current.getUserId(), other.getUserId());
            if (chatBox.isEmpty()) return result;

            List<MessageBoxModel> messages = messageBoxRepository.findByChatBoxModel(chatBox.get());
            for (MessageBoxModel message : messages) {
                result.add(messageBoxMapper.toDto(message));
            }

            if (!messages.isEmpty()) {
                MessageBoxModel lastMessage = messages.get(messages.size() - 1);
                if (lastMessage.getUser() != null && !current.getUserId().equals(lastMessage.getUser().getUserId())) {
                    MessageStatusModel status = messageStatusRepository.findByMessageBoxModelAndUser(lastMessage, current);
                    if (status == null) {
                        status = new MessageStatusModel();
                        status.setUser(current);
                        status.setMessageBoxModel(lastMessage);
                        messageStatusRepository.save(status);
                    }
                }
            }
        } catch (Exception e) {
            System.out.println("unable to fetch chats: " + e.getMessage());
        }
        return result;
    }

    private UserModel getUser() {
        if (SecurityContextHolder.getContext().getAuthentication() == null) return null;
        return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
