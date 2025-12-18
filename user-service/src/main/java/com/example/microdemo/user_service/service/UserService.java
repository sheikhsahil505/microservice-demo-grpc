package com.example.microdemo.user_service.service;

import com.example.microdemo.user_service.dto.CreateUserRequest;
import com.example.microdemo.user_service.dto.UserDto;

import java.util.List;

public interface UserService {

    UserDto createUser(CreateUserRequest req);

    UserDto getById(String id);

    List<UserDto> listAll();

    UserDto updateUser(String id, CreateUserRequest req);

    void deleteUser(String id);

}
