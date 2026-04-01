package com.example.hotel_ordering.user.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UserCartRequest {

    private Long productId;
    private int quantity;
    public Object cartService;
}