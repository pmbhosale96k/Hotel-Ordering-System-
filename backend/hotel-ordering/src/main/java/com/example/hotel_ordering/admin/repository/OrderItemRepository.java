package com.example.hotel_ordering.admin.repository;

import com.example.hotel_ordering.admin.dto.TopSellingProductResponse;
import com.example.hotel_ordering.admin.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {

    @Query("""
            select new com.example.hotel_ordering.admin.dto.TopSellingProductResponse(
                oi.productId,
                oi.productName,
                sum(oi.quantity),
                sum(oi.quantity * oi.price)
            )
            from OrderItem oi
            group by oi.productId, oi.productName
            order by sum(oi.quantity) desc
            """)
    List<TopSellingProductResponse> findTopSellingProducts();
}
