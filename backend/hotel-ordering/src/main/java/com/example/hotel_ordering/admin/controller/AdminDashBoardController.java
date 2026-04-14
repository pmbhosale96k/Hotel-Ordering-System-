package com.example.hotel_ordering.admin.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_ordering.admin.dto.AdminDashboardStatsResponse;
import com.example.hotel_ordering.admin.service.AdminDashBoardService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/admin/dashboard")
public class AdminDashBoardController {
    @Autowired
    public AdminDashBoardService service;


    @GetMapping("/stats")
    public AdminDashboardStatsResponse getStats() {
            return service.getStats();    
    }
    
}



