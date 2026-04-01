package com.example.hotel_ordering.admin.service;

import com.example.hotel_ordering.admin.dto.AdminOrderResponse;
import com.example.hotel_ordering.admin.entity.Order;
import com.example.hotel_ordering.admin.entity.OrderItem;
import com.example.hotel_ordering.admin.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminOrderService {

    @Autowired
    private OrderRepository orderRepository;

    // 📋 Get all orders (with history)
    public List<AdminOrderResponse> getAllOrders() {

        List<Order> orders = orderRepository.findAllByOrderByCreatedAtDesc();

        return orders.stream().map(order -> {

            List<AdminOrderResponse.OrderItemDTO> items =
                    order.getItems().stream().map(item ->
                            AdminOrderResponse.OrderItemDTO.builder()
                                    .productName(item.getProductName())
                                    .quantity(item.getQuantity())
                                    .price(item.getPrice())
                                    .build()
                    ).collect(Collectors.toList());

            return AdminOrderResponse.builder()
                    .orderId(order.getId())
                    .userId(order.getUserId())
                    .totalAmount(order.getTotalAmount())
                    .status(order.getStatus())
                    .createdAt(order.getCreatedAt())
                    .items(items)
                    .build();

        }).collect(Collectors.toList());
    }
}