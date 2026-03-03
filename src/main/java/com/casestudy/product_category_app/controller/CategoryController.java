package com.casestudy.product_category_app.controller;

import com.casestudy.product_category_app.entity.Category;
import com.casestudy.product_category_app.exception.CategoryNotFoundException;
import com.casestudy.product_category_app.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/categories")
public class CategoryController {
    @Autowired
    private CategoryService service;
    @PostMapping
    public Category create(@RequestBody Category c){
        return service.save(c);
    }
    @GetMapping
    public List<Category> all(){
        return service.getAll();
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategory(@PathVariable Integer id) {
        try {
            Category category = service.getCategoryById(id);
            return ResponseEntity.ok(category);
        }
        catch (CategoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
}