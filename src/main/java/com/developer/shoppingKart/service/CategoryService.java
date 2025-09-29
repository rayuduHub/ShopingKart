package com.developer.shoppingKart.service;

import com.developer.shoppingKart.dto.CategoryDTO;
import java.util.List;

public interface CategoryService {
    void addCategory(CategoryDTO categoryDTO);
    List<CategoryDTO> getAllCategories();
}