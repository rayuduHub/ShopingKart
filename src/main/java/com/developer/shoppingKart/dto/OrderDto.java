package com.developer.shoppingKart.dto;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

@Data
public class OrderDto {
    private Integer orderId;
    private Integer memberId;
    private List<Integer> productIds;
    private BigDecimal totalAmount;
}