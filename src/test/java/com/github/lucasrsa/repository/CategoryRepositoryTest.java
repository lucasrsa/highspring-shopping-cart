package com.github.lucasrsa.repository;

import com.github.lucasrsa.domain.Category;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CategoryRepositoryTest {

    private CategoryRepository repository;

    @BeforeEach
    void setUp() {
        repository = new CategoryRepository();
    }

    @Test
    void shouldReturnExistingCategoryWhenKeyIsValid() {
        Category category = repository.findByKey("FAST_FOOD");

        assertNotNull(category);
        assertEquals(9.0, category.getDiscount(), 0.0001);
    }

    @Test
    void shouldReturnDefaultCategoryWhenKeyIsUnknown() {
        Category defaultCategory = repository.findByKey("ANY");

        assertNotNull(defaultCategory);
        assertEquals(defaultCategory, repository.findByKey("OTHER")); // same instance
    }

    @Test
    void shouldAlwaysReturnSameDefaultCategoryInstance() {
        Category c1 = repository.findByKey("FOO");
        Category c2 = repository.findByKey("BAR");

        assertSame(c1, c2);
    }

    @Test
    void shouldContainPredefinedCategories() {
        assertEquals(9.0, repository.findByKey("FAST_FOOD").getDiscount(), 0.0001);
        assertEquals(7.5, repository.findByKey("BAKERY").getDiscount(), 0.0001);
        assertEquals(15.0, repository.findByKey("GROCERY").getDiscount(), 0.0001);
        assertEquals(3.75, repository.findByKey("BEVERAGE").getDiscount(), 0.0001);
    }

}