package com.example.hotel_ordering.admin.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AdminDashboardStatsResponse {

    private long totalOrders;
    private double totalRevenue;
    private long totalProducts;
    private long availableProducts;
}
