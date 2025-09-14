package com.task.management.mapper.user;

import org.springframework.stereotype.Component;

import com.task.management.dto.chat.UserFriendDto;
import com.task.management.model.user.UserModel;

@Component
public class UserFriendsMapper {
    //
    public UserFriendDto toDto(UserModel friend){
        UserFriendDto dto = new UserFriendDto();
        dto.setName(friend.getName());
        dto.setUserId(friend.getUserId());
        return dto;
    }
}
