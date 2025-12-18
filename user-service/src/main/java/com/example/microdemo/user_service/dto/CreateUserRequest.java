package com.example.microdemo.user_service.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class CreateUserRequest {
    @NotNull
    @NotBlank
    private String firstName;

    private String lastName;
    @NotBlank
    @NotEmpty
    @Email
    private String email;

    private String phoneNumber;

}
