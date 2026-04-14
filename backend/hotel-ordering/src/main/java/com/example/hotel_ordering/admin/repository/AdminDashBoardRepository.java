package com.example.hotel_ordering.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.example.hotel_ordering.admin.entity.Product;

public interface AdminDashBoardRepository extends JpaRepository<Product, Long> {
    
    long countByAvailableTrue();

    List<Product> findByAvailableTrue();


    
}
