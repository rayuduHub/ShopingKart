package com.developer.shoppingKart.service;

import com.developer.shoppingKart.dto.OrderDto;

public interface OrderService {
    void placeOrder(OrderDto orderDto);
}