package com.example.hotel_ordering.user.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.hotel_ordering.user.entity.CartItem;
import java.util.List;


@Repository
public interface CartItemRepository extends JpaRepository<CartItem,Long > {

    Optional<CartItem> findByCartIdAndProductId(Long id,Long productId);
} 