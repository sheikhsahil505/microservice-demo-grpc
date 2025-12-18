package com.example.microdemo.user_service.mapper;

import com.example.microdemo.user_service.dto.CreateUserRequest;
import com.example.microdemo.user_service.dto.UserDto;
import com.example.microdemo.user_service.entity.UserEntity;

public class UserMapper {
    public static UserEntity toEntity(CreateUserRequest req) {
        UserEntity e = new UserEntity();
        e.setFirstName(req.getFirstName());
        e.setLastName(req.getLastName());
        e.setEmail(req.getEmail());
        e.setPhoneNumber(req.getPhoneNumber());
        return e;
    }

    public static UserDto toDto(UserEntity e) {
        UserDto dto = new UserDto();
        dto.setId(e.getId());
        dto.setFirstName(e.getFirstName());
        dto.setLastName(e.getLastName());
        dto.setEmail(e.getEmail());
        dto.setPhoneNumber(e.getPhoneNumber());
        dto.setCreatedAt(e.getCreatedAt());
        return dto;
    }
}
