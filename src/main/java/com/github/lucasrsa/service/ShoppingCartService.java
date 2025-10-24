package com.github.lucasrsa.service;

import com.github.lucasrsa.domain.Catalog;
import com.github.lucasrsa.domain.Item;
import com.github.lucasrsa.dto.TotalDTO;
import com.github.lucasrsa.repository.CatalogRepository;
import com.github.lucasrsa.utils.Utils;

import java.util.ArrayList;
import java.util.List;

public class ShoppingCartService {
    private final double salesTax = 8.5;
    private final List<Item> shoppingCart = new ArrayList<>();

    private final CatalogRepository catalogRepository;

    public ShoppingCartService(CatalogRepository catalogRepository) {
        this.catalogRepository = catalogRepository;
    }

    public void addItem(String itemName, int quantity) {
        Catalog catalog = catalogRepository.findByKey(itemName);
        if (catalog == null) {
            throw new RuntimeException("Item not Found!");
        }

        Item newItem = new Item(catalog, quantity);
        shoppingCart.add(newItem);
    }

    private static double getItemSubtotal(Item item) {
        double fullPrice = item.getPrice() * item.getQuantity();
        double discount = Utils.getPercentageValue(fullPrice, item.getCategory().getDiscount());
        return fullPrice - discount;
    }

    private double getSubtotal() {
        return shoppingCart.stream().mapToDouble(ShoppingCartService::getItemSubtotal).sum();
    }

    private double getSalesTaxAmmount(double subtotal) {
        return Utils.getPercentageValue(subtotal, salesTax);
    }

    public TotalDTO checkout() {
        double subtotal = getSubtotal();
        double salesTaxAmmount = getSalesTaxAmmount(subtotal);
        double total = subtotal + salesTaxAmmount;
        return new TotalDTO(subtotal, salesTaxAmmount, total);
    }

    public void showTotal(TotalDTO total) {
        System.out.println("Subtotal (before tax): " + Utils.getValueString(total.getSubtotal()));
        System.out.println("Sales tax amount: " + Utils.getValueString(total.getSalesTax()));
        System.out.println("Total cost (after tax): " + Utils.getValueString(total.getTotalCost()));
    }
}
