package com.example.hotel_ordering.admin.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_ordering.admin.dto.AdminProductRequest;
import com.example.hotel_ordering.admin.entity.Category;
import com.example.hotel_ordering.admin.entity.Product;
import com.example.hotel_ordering.admin.repository.CategoryRepository;
import com.example.hotel_ordering.admin.repository.ProductRepository;

@Service
public class AdminProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    public String addProduct(AdminProductRequest request) {

        Optional<Category> categoryOpt = categoryRepository.findById(request.getCategoryId());

        if (categoryOpt.isEmpty()) {
            return "Category not found ❌";
        }

        Product product = new Product();
        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());
        product.setAvailable(request.isAvailable());
        product.setCategory(categoryOpt.get());

        productRepository.save(product);

        return "Product added successfully ✅";
    }

    public String deleteProduct(Long id){

        if (!productRepository.existsById(id)) {
            return "Product not found ❌";
        }

        productRepository.deleteById(id);
        return "Product deleted successfully ✅";
    }

    public String updateProduct(long id, AdminProductRequest request){

        Optional<Product> fetechdata=productRepository.findById(id);

        if(fetechdata.isEmpty()){
            return "No such product found ";
        }

        Product product=fetechdata.get();

        product.setName(request.getName());
        product.setPrice(request.getPrice());
        product.setDescription(request.getDescription());
        product.setAvailable(request.isAvailable());

        productRepository.save(product);

        return "Product updated successfully ✅ ";
    }

    public List<Product> getAllProducts(){
        return productRepository.findAll();
    }

    public List<Product> getUnAvailableProducts(){
        return productRepository.findByAvailableFalse();
    }
    
}
