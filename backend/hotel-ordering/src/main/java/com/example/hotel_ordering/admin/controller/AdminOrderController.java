package com.example.hotel_ordering.admin.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_ordering.admin.dto.AdminOrderResponse;
import com.example.hotel_ordering.admin.service.AdminOrderService;

@RestController
@RequestMapping("api/admin/orders")
public class AdminOrderController {

    @Autowired
    private AdminOrderService orderaService;

    @GetMapping
    public List<AdminOrderResponse> getAllOrders(){
        return orderaService.getAllOrders();
    }
}

