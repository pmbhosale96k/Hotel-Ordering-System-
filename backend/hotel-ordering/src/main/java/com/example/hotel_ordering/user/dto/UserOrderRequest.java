package com.example.hotel_ordering.user.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
public class UserOrderRequest {

    private List<OrderItemRequest> items;

    @Getter
    @Setter
    public static class OrderItemRequest {
        private Long productId;
        private int quantity;
    }
}