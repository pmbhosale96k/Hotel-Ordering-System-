package com.example.hotel_ordering.user.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.hotel_ordering.user.dto.UserProductResponse;
import com.example.hotel_ordering.user.service.UserProductService;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("api/user/products")
public class UserProductController {

    @Autowired 
    private UserProductService productService;

    @GetMapping()
    public List<UserProductResponse> getAllProducts() {
        return productService.getAllAvailableProducts();
    }
}
