package com.example.hotel_ordering.user.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class UserOrderResponse {

    private Long orderId;
    private double totalAmount;
    private String status;
    private LocalDateTime createdAt;

    private List<String> items;
}