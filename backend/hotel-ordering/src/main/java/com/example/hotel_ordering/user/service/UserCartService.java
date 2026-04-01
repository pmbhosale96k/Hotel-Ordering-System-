package com.example.hotel_ordering.user.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_ordering.admin.entity.Product;
import com.example.hotel_ordering.admin.repository.ProductRepository;
import com.example.hotel_ordering.user.dto.UserCartRequest;
import com.example.hotel_ordering.user.entity.Cart;
import com.example.hotel_ordering.user.entity.CartItem;
import com.example.hotel_ordering.user.repository.CartItemRepository;
import com.example.hotel_ordering.user.repository.CartRepository;

@Service
public class UserCartService {
    @Autowired
    private CartRepository cartRepository;

    @Autowired
    private CartItemRepository cartItemRepository;

    @Autowired
    private ProductRepository productRepository;

    public String addToCart(Long userId, UserCartRequest req){
        Cart cartdata=cartRepository.findByUserId(userId)
                        .orElseGet(()->{
                            Cart newcart=new Cart();
                            newcart.setUserId(userId);
                            return cartRepository.save(newcart);
                        });

        Optional<Product> prodData=productRepository.findById(req.getProductId());
         
        if (prodData.isEmpty()) {
            return "Product not found ❌";
        }

        Product product=prodData.get();

        Optional<CartItem> itemOpt=cartItemRepository.findByCartIdAndProductId(cartdata.getId(),product.getId());

        if (itemOpt.isPresent()) {
            CartItem item = itemOpt.get();
            item.setQuantity(item.getQuantity() + req.getQuantity());
            cartItemRepository.save(item);
        }else{
            CartItem item=new CartItem();
            item.setCart(cartdata);
            item.setProductId(product.getId());
            item.setProductName(product.getName());
            item.setQuantity(req.getQuantity());
            item.setPrice(product.getPrice());

            cartItemRepository.save(item);

        }

        return "Item added to cart ✅";
    }
}
