package com.task.management.service.user;

import java.util.Set;

import com.task.management.dto.chat.UserFriendDto;
import com.task.management.model.task.UserIdRequest;

public interface UserFriendRelationService {
    
    public boolean addMember(UserIdRequest userId);

    public Set<UserFriendDto> getMembers(); 
    
}
