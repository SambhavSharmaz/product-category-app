package com.casestudy.product_category_app.repository;

import com.casestudy.product_category_app.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}
