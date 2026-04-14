package com.example.hotel_ordering.admin.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.example.hotel_ordering.admin.entity.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Long>{
    
    List<Order> findByUserId(Long userId);

    List<Order> findAllByOrderByCreatedAtDesc();

    @Query(value = """
    SELECT IFNULL(SUM(o.total_Amount), 0) 
    FROM Orders o
    """, nativeQuery = true)
    double getTotalRevenue();  
}
