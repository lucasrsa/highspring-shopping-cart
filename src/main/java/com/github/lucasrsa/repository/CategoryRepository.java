package com.github.lucasrsa.repository;

import com.github.lucasrsa.domain.Category;

import java.util.HashMap;
import java.util.Map;

public class CategoryRepository {
    private final Map<String, Category> allCategories = new HashMap<>();
    private final Category defaultCategory = new Category();

    public CategoryRepository() {
        allCategories.put("FAST_FOOD", new Category(9.0));
        allCategories.put("BAKERY", new Category(7.5));
        allCategories.put("GROCERY", new Category(15.0));
        allCategories.put("BEVERAGE", new Category(3.75));
        allCategories.put("OTHER", defaultCategory);
    }

    public Category findByKey(String key) {
        return allCategories.getOrDefault(key, defaultCategory);
    }
}
