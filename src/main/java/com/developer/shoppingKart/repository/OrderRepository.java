package com.developer.shoppingKart.repository;

import com.developer.shoppingKart.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<Order, Integer> {
}