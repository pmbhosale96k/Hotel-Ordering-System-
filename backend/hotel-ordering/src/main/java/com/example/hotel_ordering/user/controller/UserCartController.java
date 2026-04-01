package com.example.hotel_ordering.user.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_ordering.user.dto.UserCartRequest;
import com.example.hotel_ordering.user.service.UserCartService;

@RestController
@RequestMapping("api/user/cart")
public class UserCartController {

    @Autowired
    private UserCartService cartService;

    @PostMapping("/add")
    public String addToCart(@RequestParam Long userId,
        @RequestBody UserCartRequest req
     )
     {
        return cartService.addToCart(userId,req);
    }

}
