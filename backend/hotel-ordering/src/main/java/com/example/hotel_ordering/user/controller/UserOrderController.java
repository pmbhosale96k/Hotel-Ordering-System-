package com.example.hotel_ordering.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_ordering.user.service.UserOrderService;

@RestController
@RequestMapping("/api/user/orders")
public class UserOrderController {

    @Autowired
    private UserOrderService userOrderService;

    @RequestMapping("/place")
    public String placeOrder(@RequestParam Long userId){
        return userOrderService.placeOrder(userId);
    }

}
