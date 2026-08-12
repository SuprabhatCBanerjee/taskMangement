package com.task.management.service.notification;

import java.util.List;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.task.management.model.notification.NotificationModel;
import com.task.management.model.notification.NotifiationStatusEnum;
import com.task.management.model.notification.NotificationTypeEnum;
import com.task.management.model.user.UserModel;
import com.task.management.repository.notification.NotificationRepository;
import com.task.management.repository.user.UserRepository;

@Service
public class NotificationService {

    private final NotificationRepository notificationRepository;
    private final UserRepository userRepository;

    public NotificationService(NotificationRepository notificationRepository, UserRepository userRepository) {
        this.notificationRepository = notificationRepository;
        this.userRepository = userRepository;
    }

    @Transactional
    public void create(UserModel sender, UserModel recipient, String message, NotificationTypeEnum type) {
        if (recipient == null || message == null || message.isBlank()) return;
        NotificationModel notification = new NotificationModel();
        notification.setSender(sender);
        notification.setRecipient(recipient);
        notification.setMessage(message);
        notification.setNotificationType(type);
        notification.setReadStatus(NotifiationStatusEnum.UNREAD);
        notificationRepository.save(notification);
    }

    @Transactional(readOnly = true)
    public List<NotificationModel> getAll() {
        UserModel user = currentUser();
        return user == null ? List.of() : notificationRepository.findByRecipientOrderByCreatedAtDesc(user);
    }

    @Transactional(readOnly = true)
    public List<NotificationModel> getUnread() {
        UserModel user = currentUser();
        return user == null ? List.of() : notificationRepository.findByRecipientAndReadStatusOrderByCreatedAtDesc(user, NotifiationStatusEnum.UNREAD);
    }

    @Transactional
    public boolean markRead(long id) {
        NotificationModel notification = notificationRepository.findById(id).orElse(null);
        UserModel user = currentUser();
        if (notification == null || user == null || notification.getRecipient() == null
                || !user.getUserId().equals(notification.getRecipient().getUserId())) return false;
        notification.setReadStatus(NotifiationStatusEnum.READ);
        notificationRepository.save(notification);
        return true;
    }

    @Transactional
    public int markAllRead() {
        int count = 0;
        for (NotificationModel notification : getUnread()) {
            notification.setReadStatus(NotifiationStatusEnum.READ);
            notificationRepository.save(notification);
            count++;
        }
        return count;
    }

    @Transactional
    public boolean delete(long id) {
        NotificationModel notification = notificationRepository.findById(id).orElse(null);
        UserModel user = currentUser();
        if (notification == null || user == null || notification.getRecipient() == null
                || !user.getUserId().equals(notification.getRecipient().getUserId())) return false;
        notificationRepository.delete(notification);
        return true;
    }

    private UserModel currentUser() {
        if (SecurityContextHolder.getContext().getAuthentication() == null) return null;
        return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
