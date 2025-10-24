package com.github.lucasrsa.repository;

import com.github.lucasrsa.domain.Catalog;
import com.github.lucasrsa.domain.Category;

import java.util.HashMap;
import java.util.Map;

public class CatalogRepository {
    private final Map<String, Catalog> allItems = new HashMap<>();

    public CatalogRepository(CategoryRepository categoryRepository) {
        Category fastFoodCategory = categoryRepository.findByKey("FAST_FOOD");
        Category bakeryCategory = categoryRepository.findByKey("BAKERY");
        Category groceryCategory = categoryRepository.findByKey("GROCERY");
        Category beverageCategory = categoryRepository.findByKey("BEVERAGE");

        allItems.put("Poutine", new Catalog("Poutine", 12.50, fastFoodCategory));
        allItems.put("Smoked Meat Sandwich", new Catalog("Smoked Meat Sandwich", 11.00, fastFoodCategory));
        allItems.put("Tourtière", new Catalog("Tourtière", 20.00, fastFoodCategory));

        allItems.put("Montreal Bagel", new Catalog("Montreal Bagel", 2.50, bakeryCategory));
        allItems.put("BeaverTail Pastry", new Catalog("BeaverTail Pastry", 5.00, bakeryCategory));

        allItems.put("Maple Syrup", new Catalog("Maple Syrup", 15.00, groceryCategory));
        allItems.put("Quebec Cheddar", new Catalog("Quebec Cheddar", 12.00, groceryCategory));
        allItems.put("Cretons", new Catalog("Cretons", 6.50, groceryCategory));
        allItems.put("Maple Butter", new Catalog("Maple Butter", 9.00, groceryCategory));

        allItems.put("Ice Cider", new Catalog("Ice Cider", 18.00, beverageCategory));
    }

    public Catalog findByKey(String key) {
        return allItems.get(key);
    }
}
