package com.developer.shoppingKart.service;

import com.developer.shoppingKart.dto.ProductDto;
import java.util.List;

public interface ProductService {
    void addProduct(ProductDto productDto);
    List<ProductDto> getAllProducts();
}