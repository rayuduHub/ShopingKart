package com.developer.shoppingKart.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {
    private Integer productId;
    private String productName;
    private BigDecimal price;
    private Integer stock;
    private Integer categoryId;
}