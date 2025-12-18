package com.example.microdemo.user_service.controller;

import com.example.microdemo.user_service.dto.CreateUserRequest;
import com.example.microdemo.user_service.dto.UserDto;
import com.example.microdemo.user_service.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    public ResponseEntity<UserDto> create(@Valid @RequestBody CreateUserRequest createUserRequest) {
        UserDto user = userService.createUser(createUserRequest);
        return ResponseEntity.created(URI.create("api/users" + user.getId())).body(user);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserDto> get(@PathVariable("id") String id) {
        return ResponseEntity.ok(userService.getById(id));
    }

    @GetMapping
    public ResponseEntity<List<UserDto>> list() {
        return ResponseEntity.ok(userService.listAll());
    }

    @PutMapping("{id}")
    public ResponseEntity<UserDto> updateUser(@Valid @RequestBody CreateUserRequest createUserRequest,
                                              @PathVariable("id") String id) {
        return ResponseEntity.ok(userService.updateUser(id, createUserRequest));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable("id") String id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }

}
