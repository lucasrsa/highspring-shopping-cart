package com.github.lucasrsa.domain;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Item {
    private String name;
    private double price;
    private int quantity;
    private final Category category;

    public Item(Catalog catalog, int quantity) {
        this(
                catalog.getName(),
                catalog.getPrice(),
                quantity,
                catalog.getCategory()
        );
    }
}
