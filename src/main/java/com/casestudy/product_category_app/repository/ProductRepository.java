package com.casestudy.product_category_app.repository;

import com.casestudy.product_category_app.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepository extends JpaRepository<Product, Integer> {
    List<Product> findByProductName(String productName);
    List<Product> findByCategoryCategoryId(Integer categoryId);
}
