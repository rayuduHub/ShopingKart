package com.developer.shoppingKart.repository;

import com.developer.shoppingKart.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Integer> {
}