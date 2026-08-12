package com.task.management.repository.notification;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.task.management.model.notification.NotificationModel;
import com.task.management.model.notification.NotifiationStatusEnum;
import com.task.management.model.user.UserModel;

public interface NotificationRepository extends JpaRepository<NotificationModel, Long> {
    List<NotificationModel> findByRecipientOrderByCreatedAtDesc(UserModel recipient);
    List<NotificationModel> findByRecipientAndReadStatusOrderByCreatedAtDesc(UserModel recipient, NotifiationStatusEnum status);
}
