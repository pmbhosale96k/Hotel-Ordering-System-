package com.example.hotel_ordering.admin.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class AdminProductAvailabilityResponse {
    private Long productId;
    private String productName;
    private boolean available;
    private String status;
}
