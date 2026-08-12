package com.task.management.service.user.impl;

import java.util.HashSet;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.task.management.dto.chat.UserFriendDto;
import com.task.management.mapper.user.UserFriendsMapper;
import com.task.management.model.task.UserIdRequest;
import com.task.management.model.user.UserModel;
import com.task.management.repository.user.UserRepository;
import com.task.management.service.user.UserFriendRelationService;
import com.task.management.model.notification.NotificationTypeEnum;
import com.task.management.service.notification.NotificationService;

@Service
public class UserFriendRelationServiceImpl implements UserFriendRelationService {

    @Autowired
    private UserRepository userRepository;

    private final UserFriendsMapper friendsMapper = new UserFriendsMapper();

    @Autowired
    private NotificationService notificationService;

    @Override
    public boolean addMember(UserIdRequest request) {
        try {
            UserModel user = getUser();
            UserModel friend = request == null ? null : userRepository.findByUserId(request.getUserId());
            if (user == null || friend == null || user.getUserId().equals(friend.getUserId())) return false;
            if (user.getRelatedUsers().add(friend)) {
                userRepository.save(user);
                notificationService.create(user, friend, user.getName() + " added you as a member", NotificationTypeEnum.FRIEND_REQUEST);
            }
            return true;
        } catch (Exception e) {
            System.out.println("unable to add member: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Set<UserFriendDto> getMembers() {
        UserModel user = getUser();
        if (user == null) return new HashSet<>();
        Set<UserFriendDto> result = new HashSet<>();
        for (UserModel friend : user.getRelatedUsers()) {
            result.add(friendsMapper.toDto(friend));
        }
        return result;
    }

    private UserModel getUser() {
        if (SecurityContextHolder.getContext().getAuthentication() == null) return null;
        return userRepository.findByUsername(SecurityContextHolder.getContext().getAuthentication().getName());
    }
}
