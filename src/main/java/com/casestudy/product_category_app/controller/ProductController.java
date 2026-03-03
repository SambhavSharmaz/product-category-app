package com.casestudy.product_category_app.controller;

import com.casestudy.product_category_app.entity.Product;
import com.casestudy.product_category_app.exception.CategoryNotFoundException;
import com.casestudy.product_category_app.exception.InvalidProductDataException;
import com.casestudy.product_category_app.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService service;
    @GetMapping("/category/{categoryId}")
    public List<Product> getByCategory(@PathVariable Integer categoryId){
        return service.getByCategory(categoryId);
    }
    @PostMapping("/{categoryId}")
    public ResponseEntity<?> addProduct(@PathVariable Integer categoryId, @RequestBody Product product) {
        try {
            Product saved = service.addProduct(categoryId, product);
            return ResponseEntity.ok(saved);
        }
        catch (CategoryNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
        catch (InvalidProductDataException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        }
    }
}