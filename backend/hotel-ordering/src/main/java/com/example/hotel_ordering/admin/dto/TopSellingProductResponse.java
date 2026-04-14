package com.example.hotel_ordering.admin.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class TopSellingProductResponse {

    private Long productId;
    private String productName;
    private Long totalQuantitySold;
    private Double totalRevenue;
}
