package com.restaurant.model;

import com.restaurant.exception.InvalidMenuItemException;

import java.math.BigDecimal;
import java.util.Objects;

public abstract class MenuItem {

    private final String id;
    private final String name;
    private final BigDecimal price;

    public MenuItem(String id, String name, BigDecimal price) {

        if (id == null || id.isBlank()) {
            throw new InvalidMenuItemException(
                    "Menu item ID cannot be empty."
            );
        }

        if (name == null || name.isBlank()) {
            throw new InvalidMenuItemException(
                    "Menu item name cannot be empty."
            );
        }

        if (price == null || price.signum() < 0) {
            throw new InvalidMenuItemException(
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

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (object == null || getClass() != object.getClass()) {
            return false;
        }

        MenuItem menuItem = (MenuItem) object;
        return id.equals(menuItem.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(getClass(), id);
    }
}