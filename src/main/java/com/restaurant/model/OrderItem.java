
package com.restaurant.model;

import com.restaurant.exception.InvalidOrderException;

import java.math.BigDecimal;

public class OrderItem {

    private final MenuItem menuItem;
    private int quantity;

    public OrderItem(MenuItem menuItem, int quantity) {
        if (menuItem == null) {
            throw new InvalidOrderException(
                "Menu item cannot be null."
            );
        }

        if (quantity <= 0) {
            throw new InvalidOrderException(
                "Quantity must be greater than zero."
            );
        }

        this.menuItem = menuItem;
        this.quantity = quantity;
    }

    public MenuItem getMenuItem() {
        return menuItem;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        if (quantity <= 0) {
            throw new InvalidOrderException(
                "Quantity must be greater than zero."
            );
        }

        this.quantity = quantity;
    }

    public BigDecimal getSubtotal() {
        return menuItem.getPrice()
                .multiply(BigDecimal.valueOf(quantity));
    }
}
