package com.example.hotel_ordering.user.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_ordering.admin.entity.Order;
import com.example.hotel_ordering.admin.entity.OrderItem;
import com.example.hotel_ordering.admin.repository.OrderRepository;
import com.example.hotel_ordering.user.entity.Cart;
import com.example.hotel_ordering.user.entity.CartItem;
import com.example.hotel_ordering.user.repository.CartItemRepository;
import com.example.hotel_ordering.user.repository.CartRepository;

@Service
public class UserOrderService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private OrderRepository orderRepository;

    public String placeOrder(Long userId){

        Cart cart =cartRepository.findByUserId(userId).orElseThrow(
            ()->new RuntimeException("Cart not found ❌"));
        
        List<CartItem> cartItems=cart.getItems();
        if(cartItems.isEmpty()){
            return "Cart is empty ";
        }

        Order order =new Order();
        order.setUserId(userId);
        order.setStatus("PLACED");
        order.setCreatedAt(LocalDateTime.now());

        double totalAmount=0;

        for(CartItem cartItem:cartItems){
            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(order);

            orderItem.setProductId(cartItem.getProductId());
            orderItem.setProductName(cartItem.getProductName());
            orderItem.setQuantity(cartItem.getQuantity());
            orderItem.setPrice(cartItem.getPrice());

            totalAmount += cartItem.getPrice() * cartItem.getQuantity();

            order.getItems().add(orderItem);
        }
        
        order.setTotalAmount(totalAmount);

        // 4. Save Order (cascade saves items)
        orderRepository.save(order);

        // 5. Clear Cart
        cartItemRepository.deleteAll(cartItems); 

        return "Order placed successfully ✅";
    }

}
