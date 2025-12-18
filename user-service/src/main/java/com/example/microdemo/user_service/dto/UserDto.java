package com.example.microdemo.user_service.dto;

import lombok.Data;

import java.time.OffsetDateTime;

@Data
public class UserDto {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private OffsetDateTime createdAt;

}
