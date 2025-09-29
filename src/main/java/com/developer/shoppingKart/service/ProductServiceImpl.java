package com.developer.shoppingKart.service;

import com.developer.shoppingKart.dto.ProductDto;
import com.developer.shoppingKart.entity.Category;
import com.developer.shoppingKart.entity.Product;
import com.developer.shoppingKart.repository.CategoryRepository;
import com.developer.shoppingKart.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductServiceImpl implements ProductService {

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public void addProduct(ProductDto productDto) {
        Category category = categoryRepository.findById(productDto.getCategoryId())
                .orElseThrow(() -> new RuntimeException("Category not found"));

        Product product = new Product();
        product.setProductName(productDto.getProductName());
        product.setPrice(productDto.getPrice());
        product.setStock(productDto.getStock());
        product.setCategory(category);
        productRepository.save(product);
    }

    @Override
    public List<ProductDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(product -> {
                    ProductDto dto = new ProductDto();
                    dto.setProductId(product.getProductId());
                    dto.setProductName(product.getProductName());
                    dto.setPrice(product.getPrice());
                    dto.setStock(product.getStock());
                    dto.setCategoryId(product.getCategory().getCategoryId());
                    return dto;
                })
                .collect(Collectors.toList());
    }
}