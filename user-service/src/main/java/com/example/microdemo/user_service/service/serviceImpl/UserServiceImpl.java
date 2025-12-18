package com.example.microdemo.user_service.service.serviceImpl;


import com.example.microdemo.user_service.dto.CreateUserRequest;
import com.example.microdemo.user_service.dto.UserDto;
import com.example.microdemo.user_service.entity.UserEntity;
import com.example.microdemo.user_service.exception.NotFoundException;
import com.example.microdemo.user_service.kafkaProducer.UserEventProducer;
import com.example.microdemo.user_service.mapper.UserMapper;
import com.example.microdemo.user_service.repository.UserRepository;
import com.example.microdemo.user_service.service.UserService;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository repo;
    private final UserEventProducer notificationService;

    public UserServiceImpl(UserRepository repo,UserEventProducer notificationService) {
        this.repo = repo;
        this.notificationService = notificationService;
    }

    @Override
    @Transactional
    public UserDto createUser(CreateUserRequest req) {
        if (repo.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("email is already exists");
        }
        UserEntity entity = UserMapper.toEntity(req);
        entity.setCreatedAt(OffsetDateTime.now());
        UserEntity save = repo.save(entity);
        notificationService.publishUserCreatedEvent(save);
        return UserMapper.toDto(save);
    }

    @Override
    @Transactional(readOnly = true)
    public UserDto getById(String id) {
        UserEntity userNotFound = repo.findById(id).orElseThrow(() -> new NotFoundException(HttpStatus.NOT_FOUND, "User Not Found"));
        return UserMapper.toDto(userNotFound);
    }
    @Value("${server.port}")
    private String port;
    @Override
    @Transactional(readOnly = true)
    public List<UserDto> listAll() {
        return repo.findAll().stream().map(UserMapper::toDto).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public UserDto updateUser(String id, CreateUserRequest req) {
        UserEntity e = repo.findById(id).orElseThrow(() -> new NotFoundException(HttpStatus.NOT_FOUND, "user not found"));
        e.setFirstName(req.getFirstName());
        e.setLastName(req.getLastName());
        if (!e.getEmail().equalsIgnoreCase(req.getEmail()) && repo.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("email already exist");
        }
        e.setEmail(req.getEmail());
        e.setPhoneNumber(req.getPhoneNumber());
        UserEntity save = repo.save(e);
        return UserMapper.toDto(save);
    }

    @Override
    @Transactional
    public void deleteUser(String id) {
        if (!repo.existsByEmail(id)) throw new NotFoundException(HttpStatus.NOT_FOUND, "User Not Found ");
        repo.deleteById(id);
    }
}
