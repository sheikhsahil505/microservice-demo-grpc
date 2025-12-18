package com.microdemo.controller;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.client.loadbalancer.LoadBalanced;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/report")
public class ReportRestTemplateController {

    private final RestTemplate restTemplate;

    public ReportRestTemplateController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/rest")
    @CircuitBreaker(name = "userServiceCB", fallbackMethod = "fallbackForUserService")

    public List<Object> getAllUsers() throws RestClientException {
        String url = "http://user-service/api/users";
        return restTemplate.getForObject(url, List.class);
    }


    public List<Object> fallbackForUserService(Throwable ex) {
        System.out.println("Fallback triggered due to: " + ex.getClass().getSimpleName());
        return List.of(
                Map.of(
                        "message", "User service is unavailable try after some time ",
                        "reason", ex.getMessage()
                )
        );
    }

}