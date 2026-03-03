package com.casestudy.product_category_app.service;

import com.casestudy.product_category_app.entity.Category;
import com.casestudy.product_category_app.entity.Product;
import com.casestudy.product_category_app.exception.ProductNotFoundException;
import com.casestudy.product_category_app.repository.CategoryRepository;
import com.casestudy.product_category_app.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepo;
    @Autowired
    private CategoryRepository categoryRepo;

    public Product addProduct(Integer categoryId, Product product){
        Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new RuntimeException("Category not found"));
        product.setCategory(category);
        return productRepo.save(product);
    }
    public List<Product> getByCategory(Integer categoryId){
        return productRepo.findByCategoryCategoryId(categoryId);
    }
    public Product getProductById(Integer id) {
        return productRepo.findById(id).orElseThrow(() -> new ProductNotFoundException("Product not found with id: " + id));
    }
}
