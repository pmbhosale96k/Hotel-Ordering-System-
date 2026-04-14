package com.example.hotel_ordering.admin.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_ordering.admin.dto.AdminDashboardStatsResponse;
import com.example.hotel_ordering.admin.repository.OrderRepository;
import com.example.hotel_ordering.admin.repository.ProductRepository;

@Service
public class AdminDashBoardService {

    @Autowired
    private OrderRepository orderRepository;

    @Autowired
    private ProductRepository productRepository;


    public AdminDashboardStatsResponse getStats() {
        long totalOrders = orderRepository.count();
       long totalProducts = productRepository.count();
         long availableProducts = productRepository.findByAvailableTrue().size();
        double totalRevenue = orderRepository.getTotalRevenue();

        return AdminDashboardStatsResponse.builder()
                .totalOrders(totalOrders)
                .totalProducts(totalProducts)
                .availableProducts(availableProducts)
                .totalRevenue(totalRevenue)
                .build();
    }
    
}
