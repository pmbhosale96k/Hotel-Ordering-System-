package com.example.hotel_ordering.admin.controller;

import com.example.hotel_ordering.admin.dto.AdminProductRequest;
import com.example.hotel_ordering.admin.entity.Product;
import com.example.hotel_ordering.admin.service.AdminProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/admin/products")
public class AdminProductController {

    @Autowired
    private AdminProductService productService;

    //  Add Product
    @PostMapping
    public String addProduct(@RequestBody AdminProductRequest request) {
        return productService.addProduct(request);
    }

    // Get All Products
    @GetMapping
    public List<Product> getAllProducts() {
        return productService.getAllProducts();
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id) {
        return productService.deleteProduct(id);
    }

    // ✏️ Update Product
    @PutMapping("/{id}")
    public String updateProduct(@PathVariable Long id,
                                @RequestBody AdminProductRequest request) {
        return productService.updateProduct(id, request);
    }
}