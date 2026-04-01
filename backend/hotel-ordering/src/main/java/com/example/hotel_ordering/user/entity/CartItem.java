package com.example.hotel_ordering.user.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long productId;
    private String productName;

    private int quantity;
    private double price;

    // 🔗 Many items → one cart
    @ManyToOne
    @JoinColumn(name = "cart_id")
    private Cart cart;
}