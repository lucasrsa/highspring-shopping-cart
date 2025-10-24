package com.github.lucasrsa;

import com.github.lucasrsa.dto.TotalDTO;
import com.github.lucasrsa.repository.CatalogRepository;
import com.github.lucasrsa.repository.CategoryRepository;
import com.github.lucasrsa.service.ShoppingCartService;

public class Main {
    public static void main(String[] args) {
        CategoryRepository categoryRepository = new CategoryRepository();
        CatalogRepository catalogRepository = new CatalogRepository(categoryRepository);
        ShoppingCartService shoppingCartService = new ShoppingCartService(catalogRepository);

        shoppingCartService.addItem("Poutine", 2);
        shoppingCartService.addItem("Smoked Meat Sandwich", 1);
        shoppingCartService.addItem("Maple Syrup", 3);
        shoppingCartService.addItem("Montreal Bagel", 6);
        shoppingCartService.addItem("Tourtière", 1);
        shoppingCartService.addItem("Ice Cider", 2);
        shoppingCartService.addItem("BeaverTail Pastry", 4);
        shoppingCartService.addItem("Cretons", 1);
        shoppingCartService.addItem("Maple Butter", 2);

        TotalDTO totalDTO = shoppingCartService.checkout();
        shoppingCartService.showTotal(totalDTO);
    }
}