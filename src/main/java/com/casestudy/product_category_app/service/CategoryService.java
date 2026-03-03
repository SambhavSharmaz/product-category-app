package com.casestudy.product_category_app.service;

import com.casestudy.product_category_app.entity.Category;
import com.casestudy.product_category_app.exception.CategoryNotFoundException;
import com.casestudy.product_category_app.repository.CategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategoryService {
    @Autowired
    private CategoryRepository categoryRepo;
    public Category save(Category c){
        return categoryRepo.save(c);
    }
    public List<Category> getAll(){
        return categoryRepo.findAll();
    }
    public Category getCategoryById(Integer id) {
        return categoryRepo.findById(id).orElseThrow(() -> new CategoryNotFoundException("Category not found with id: " + id));
    }
}