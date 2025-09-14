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


@Service
public class UserFriendRelationServiceImpl implements UserFriendRelationService{

    @Autowired
    private UserRepository userRepository;

    private final UserFriendsMapper friendsMapper = new UserFriendsMapper();

    @Override
    public boolean addMember(UserIdRequest userId) {
        try {
            UserModel user = getUser();
            UserModel friend = this.userRepository.findByUserId(userId.getUserId());
            user.getRelatedUsers().add(friend);
            this.userRepository.save(user);
            return true;
        } catch (Exception e) {
            System.out.println("unable to add member (service): " + e.getMessage());
            return false;
        }
    }

    
    //for fetching friends
    @Override
    public Set<UserFriendDto> getMembers() {
       try {
            Set<UserModel> friends = this.userRepository.findById(getUser().getId()).getRelatedUsers();
            Set<UserFriendDto> result = new HashSet<>();
            friends.forEach(friend -> result.add(this.friendsMapper.toDto(friend)));
            return result;
       } catch (Exception e) {
            return null;
       }
    }



    private UserModel getUser(){
        String username = SecurityContextHolder.getContext().getAuthentication().getName();
        return this.userRepository.findByUsername(username);
    }
}
