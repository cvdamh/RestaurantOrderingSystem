package com.restaurant.model;

import java.math.BigDecimal;

public abstract class MenuItem {

    private final String id;
    private final String name;
    private final BigDecimal price;

    public MenuItem(String id, String name, BigDecimal price) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException(
                "Menu item ID cannot be empty."
            );
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                "Menu item name cannot be empty."
            );
        }

        if (price == null || price.signum() < 0) {
            throw new IllegalArgumentException(
                "Price cannot be null or negative."
            );
        }

        this.id = id;
        this.name = name;
        this.price = price;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public BigDecimal getPrice() {
        return price;
    }
}