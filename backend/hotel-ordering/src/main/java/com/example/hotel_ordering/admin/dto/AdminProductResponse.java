package com.example.hotel_ordering.admin.dto;

import lombok.*;

@Getter
@Setter
@Builder
public class AdminProductResponse {
    private Long id;
    private String name;
    private double price;
    private String categoryName;
    private boolean available;
}