package com.microdemo.service;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class ReportService {
    private final RestTemplate restTemplate;

    public ReportService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @CircuitBreaker(name = "userServiceCB", fallbackMethod = "fallbackForUserService")
    public List<Object> getAllUsers() throws RestClientException {
        System.out.println("getAllUsers");
        String url = "http://localhost:8082/api/users/";
        return restTemplate.getForObject(url, List.class);
    }

    public List<Object> fallbackForUserService(RestClientException ex){
        return List.of(
                "Service are not available for some time");

    }


}
