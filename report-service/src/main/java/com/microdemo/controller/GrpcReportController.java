package com.microdemo.controller;

import com.microdemo.grpcService.UserDto;
import com.microdemo.grpcService.UserReportsGrpcClient;
import com.microdemo.service.ReportService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping(value = "/api/report")
public class GrpcReportController {

    private final ReportService reportService;
    private final UserReportsGrpcClient userService;

    public GrpcReportController(ReportService reportService, UserReportsGrpcClient userService) {
        this.reportService = reportService;
        this.userService = userService;
    }

    @GetMapping
    public List<Object> getAllUsers() {
        return reportService.getAllUsers();
    }

    @GetMapping("/grpc")
    public ResponseEntity<List<UserDto>> getAllUserReportsFromGrpc() {
        return userService.getAllUsers();
    }
}
