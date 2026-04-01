package com.example.hotel_ordering.admin.dto;

import lombok.*;

@Getter
@Setter
public class AdminProductRequest {
    private String name;
    private String description;
    private double price;
    private Long categoryId;
    private boolean available;
}