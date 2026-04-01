package com.example.hotel_ordering.user.dto;

import lombok.*;

import java.util.List;

@Getter
@Setter
@Builder
public class UserCartResponse {

    private Long cartId;
    private Long userId;
    private List<CartItemDTO> items;

    @Getter
    @Setter
    @Builder
    public static class CartItemDTO {
        private String productName;
        private int quantity;
        private double price;
    }
}