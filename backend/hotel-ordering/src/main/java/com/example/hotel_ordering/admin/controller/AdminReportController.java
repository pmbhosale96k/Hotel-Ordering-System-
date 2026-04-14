package com.example.hotel_ordering.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_ordering.admin.dto.TopSellingProductResponse;
import com.example.hotel_ordering.admin.service.AdminReportService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/api/admin/reports")
public class AdminReportController {

    @Autowired
    public AdminReportService adminReportService;

    @GetMapping("/top-products")
    public List<TopSellingProductResponse> getTopSellingProducts(){
        return adminReportService.getTopSellingProducts();
    }




    
}
