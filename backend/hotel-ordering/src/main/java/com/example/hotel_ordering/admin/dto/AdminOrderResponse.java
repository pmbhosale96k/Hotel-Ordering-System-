package com.example.hotel_ordering.admin.dto;

import lombok.*;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class AdminOrderResponse {

    private Long orderId;
    private Long userId;
    private double totalAmount;
    private String status;
    private LocalDateTime createdAt;

    private List<OrderItemDTO> items;

    @Getter
    @Setter
    @Builder
    public static class OrderItemDTO {
        private String productName;
        private int quantity;
        private double price;
    }
}