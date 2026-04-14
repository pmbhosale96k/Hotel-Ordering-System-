package com.example.hotel_ordering.admin.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_ordering.admin.dto.TopSellingProductResponse;
import com.example.hotel_ordering.admin.repository.OrderItemRepository;

@Service
public class AdminReportService {

    @Autowired
    private  OrderItemRepository orderItemRepository;

    public List<TopSellingProductResponse> getTopSellingProducts(){
        return orderItemRepository.findTopSellingProducts();
    }
}
