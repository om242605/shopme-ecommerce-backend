package com.shopme.ecommerce.service;

import com.shopme.ecommerce.entity.Category;
import java.util.List;

public interface CategoryService {
    Category createCategory(Category category);
    List<Category> getAllCategories();
}
