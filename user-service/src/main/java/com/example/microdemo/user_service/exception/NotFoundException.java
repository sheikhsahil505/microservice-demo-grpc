package com.example.microdemo.user_service.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.server.ResponseStatusException;

public class NotFoundException extends ResponseStatusException {
    public NotFoundException(HttpStatusCode status, String reason) {
        super(HttpStatus.NOT_FOUND, reason);
    }
}
