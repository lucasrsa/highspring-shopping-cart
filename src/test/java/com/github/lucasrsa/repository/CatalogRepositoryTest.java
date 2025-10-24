package com.github.lucasrsa.repository;

import com.github.lucasrsa.domain.Catalog;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CatalogRepositoryTest {
    private CatalogRepository catalogRepository;
    private CategoryRepository categoryRepository;

    @BeforeEach
    void setUp() {
        categoryRepository = new CategoryRepository();
        catalogRepository = new CatalogRepository(categoryRepository);
    }

    @Test
    void shouldReturnCatalogItemWhenKeyExists() {
        Catalog poutine = catalogRepository.findByKey("Poutine");

        assertNotNull(poutine);
        assertEquals("Poutine", poutine.getName());
        assertEquals(12.50, poutine.getPrice(), 0.0001);
        assertEquals(categoryRepository.findByKey("FAST_FOOD"), poutine.getCategory());
    }

    @Test
    void shouldReturnNullWhenItemDoesNotExist() {
        Catalog nonexistent = catalogRepository.findByKey("Nonexistent Item");

        assertNull(nonexistent);
    }

    @Test
    void shouldAssignCorrectCategoryToItems() {
        Catalog bagel = catalogRepository.findByKey("Montreal Bagel");
        Catalog cider = catalogRepository.findByKey("Ice Cider");

        assertEquals(categoryRepository.findByKey("BAKERY"), bagel.getCategory());
        assertEquals(categoryRepository.findByKey("BEVERAGE"), cider.getCategory());
    }

    @Test
    void shouldHaveCorrectPricesForItems() {
        assertEquals(5.00, catalogRepository.findByKey("BeaverTail Pastry").getPrice(), 0.0001);
        assertEquals(9.00, catalogRepository.findByKey("Maple Butter").getPrice(), 0.0001);
        assertEquals(18.00, catalogRepository.findByKey("Ice Cider").getPrice(), 0.0001);
    }

}