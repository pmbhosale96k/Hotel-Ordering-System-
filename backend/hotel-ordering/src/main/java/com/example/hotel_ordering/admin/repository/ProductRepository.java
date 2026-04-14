package com.example.hotel_ordering.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.hotel_ordering.admin.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

    List<Product> findByAvailable(boolean available);

    List<Product> findByCategoryId(Long categoryId);

    List<Product> findByNameContainingIgnoreCase(String name); 

    List<Product> findByAvailableFalse();

    List<Product> findByAvailableTrue();
      
} 