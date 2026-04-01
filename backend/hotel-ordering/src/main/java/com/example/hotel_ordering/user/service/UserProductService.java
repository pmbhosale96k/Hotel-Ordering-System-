package com.example.hotel_ordering.user.service;

import com.example.hotel_ordering.admin.entity.Product;
import com.example.hotel_ordering.admin.repository.ProductRepository;
import com.example.hotel_ordering.user.dto.UserProductResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserProductService {

    @Autowired
    private ProductRepository productRepository;

    public List<UserProductResponse> getAllAvailableProducts() {

        List<Product> products = productRepository.findByAvailable(true);

        return products.stream().map(product ->
                UserProductResponse.builder()
                        .id(product.getId())
                        .name(product.getName())
                        .description(product.getDescription())
                        .price(product.getPrice())
                        .build()
        ).collect(Collectors.toList());
    }
}