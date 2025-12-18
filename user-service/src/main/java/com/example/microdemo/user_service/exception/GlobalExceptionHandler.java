package com.example.microdemo.user_service.exception;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

import java.util.HashMap;
import java.util.Map;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {


    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<Object> handleNotFound(NotFoundException ex) {
        Map<String, Object> map = new HashMap<>();
        map.put("error", "not_found");
        map.put("message", ex.getReason());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(map);
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex,
                                                                  HttpHeaders headers,
                                                                  HttpStatusCode status,
                                                                  WebRequest request) {
        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().
                forEach(e -> errors.put(e.getField(), e.getDefaultMessage()));

        Map<String, Object> map = new HashMap<>();
        map.put("details", errors);
        map.put("error", "validation errors");
        return ResponseEntity.badRequest().body(map);
    }

    @ExceptionHandler
    public ResponseEntity<Object> otherHandler(Exception ex) {
        Map<String, Object> map = new HashMap<>();
        map.put("errors", "Internal Server Error");
        map.put("details", ex.getMessage());
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(map);

    }

}
