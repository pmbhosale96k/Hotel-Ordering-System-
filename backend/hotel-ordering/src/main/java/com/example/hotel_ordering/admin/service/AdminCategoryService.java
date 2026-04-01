package com.example.hotel_ordering.admin.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.hotel_ordering.admin.entity.Category;
import com.example.hotel_ordering.admin.repository.CategoryRepository;

@Service
public class AdminCategoryService {
    @Autowired
    private CategoryRepository categoryRepository;

    public String addCategory(String name){

        Optional<Category> extingCategeeory=categoryRepository.findByName(name);

        if(extingCategeeory.isPresent()){
                        return "Category already exists ";

        }

        Category category=new Category();
        category.setName(name);

        categoryRepository.save(category);

        return "Category added ";

    }
}
