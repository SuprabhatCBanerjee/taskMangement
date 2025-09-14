package com.task.management.mapper;

import com.task.management.dto.RoleDto;
import com.task.management.model.user.RoleModel;

public class RoleMapper {
    //to entity
    public RoleModel toEntity(RoleDto roleDto){
        RoleModel role = new RoleModel();
        role.setRole(roleDto.getRoles());
        role.setDescription(roleDto.getDescription());
        return role;
    } 
    
    //to dto
    public RoleDto toDto(RoleModel roleModel){
        RoleDto dto = new RoleDto();
        dto.setRoles(roleModel.getRole());
        dto.setDescription(roleModel.getDescription());
        return dto;
    }
}
