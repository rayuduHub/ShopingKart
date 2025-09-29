package com.developer.shoppingKart.repository;

import com.developer.shoppingKart.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}