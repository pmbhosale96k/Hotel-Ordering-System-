package com.example.hotel_ordering.user.dto;

import lombok.*;

@Getter
@Setter
@Builder
public class UserProductResponse {

    private Long id;
    private String name;
    private String description;
    private double price;
}