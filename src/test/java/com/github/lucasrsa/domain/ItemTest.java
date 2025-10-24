package com.github.lucasrsa.domain;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ItemTest {

    private Category category;

    @BeforeEach
    void setUp() {
        category = new Category();
    }


    @Test
    void shouldCreateItemFromCatalog() {
        Catalog catalog = new Catalog("Poutine", 12.50, category);

        Item item = new Item(catalog, 3);

        assertEquals("Poutine", item.getName());
        assertEquals(12.50, item.getPrice(), 0.0001);
        assertEquals(3, item.getQuantity());
        assertSame(category, item.getCategory());
    }

    @Test
    void shouldUseAllArgsConstructor() {
        Item item = new Item("Maple Syrup", 15.00, 2, category);

        assertEquals("Maple Syrup", item.getName());
        assertEquals(15.00, item.getPrice(), 0.0001);
        assertEquals(2, item.getQuantity());
        assertSame(category, item.getCategory());
    }

}