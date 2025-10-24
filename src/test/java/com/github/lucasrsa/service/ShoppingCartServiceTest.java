package com.github.lucasrsa.service;

import com.github.lucasrsa.domain.Catalog;
import com.github.lucasrsa.domain.Category;
import com.github.lucasrsa.dto.TotalDTO;
import com.github.lucasrsa.repository.CatalogRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

class ShoppingCartServiceTest {

    private CatalogRepository catalogRepository;
    private ShoppingCartService service;

    @BeforeEach
    void setUp() {
        catalogRepository = Mockito.mock(CatalogRepository.class);
        service = new ShoppingCartService(catalogRepository);
    }

    @Test
    void shouldAddItemAndCalculateTotalsCorrectly() {
        Category fastFoodCategory = new Category(9.0); // 9% discount
        Catalog mockCatalog = new Catalog("Poutine", 10.00, fastFoodCategory);

        when(catalogRepository.findByKey("Poutine")).thenReturn(mockCatalog);

        service.addItem("Poutine", 2);
        TotalDTO total = service.checkout();

        // Full price = 20.00, discount = 9%, subtotal = 18.20
        double expectedSubtotal = 20.00 - (20.00 * 0.09);
        double expectedTax = expectedSubtotal * 0.085;
        double expectedTotal = expectedSubtotal + expectedTax;

        assertEquals(expectedSubtotal, total.getSubtotal(), 0.001);
        assertEquals(expectedTax, total.getSalesTax(), 0.001);
        assertEquals(expectedTotal, total.getTotalCost(), 0.001);

        verify(catalogRepository, times(1)).findByKey("Poutine");
    }

    @Test
    void shouldThrowExceptionWhenItemNotFound() {
        when(catalogRepository.findByKey("Nonexistent")).thenReturn(null);

        Exception ex = assertThrows(RuntimeException.class, () -> service.addItem("Nonexistent", 1));
        assertEquals("Item not Found!", ex.getMessage());

        verify(catalogRepository, times(1)).findByKey("Nonexistent");
    }

    @Test
    void shouldHandleMultipleItemsAndCombineTotals() {
        Category grocery = new Category(15.0);
        Category beverage = new Category(3.75);

        Catalog syrup = new Catalog("Maple Syrup", 15.00, grocery);
        Catalog cider = new Catalog("Ice Cider", 10.00, beverage);

        when(catalogRepository.findByKey("Maple Syrup")).thenReturn(syrup);
        when(catalogRepository.findByKey("Ice Cider")).thenReturn(cider);

        service.addItem("Maple Syrup", 1);
        service.addItem("Ice Cider", 2);
        TotalDTO total = service.checkout();

        double syrupSubtotal = 15.00 - (15.00 * 0.15);
        double ciderSubtotal = (10.00 * 2) - ((10.00 * 2) * 0.0375);
        double subtotal = syrupSubtotal + ciderSubtotal;
        double tax = subtotal * 0.085;
        double totalCost = subtotal + tax;

        assertEquals(subtotal, total.getSubtotal(), 0.001);
        assertEquals(tax, total.getSalesTax(), 0.001);
        assertEquals(totalCost, total.getTotalCost(), 0.001);

        verify(catalogRepository).findByKey("Maple Syrup");
        verify(catalogRepository).findByKey("Ice Cider");
    }

    @Test
    void shouldHandleEmptyCart() {
        TotalDTO total = service.checkout();

        assertEquals(0.0, total.getSubtotal());
        assertEquals(0.0, total.getSalesTax());
        assertEquals(0.0, total.getTotalCost());

        verifyNoInteractions(catalogRepository);
    }


}