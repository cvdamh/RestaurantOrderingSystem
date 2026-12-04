package com.restaurant.factory;

import com.restaurant.exception.InvalidMenuItemException;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Food;
import com.restaurant.model.Drink;
import com.restaurant.model.Dessert;

import java.math.BigDecimal;

public class MenuItemFactory {

    private MenuItemFactory() {
        // Prevent creating factory objects
    }

    public static MenuItem createMenuItem(
            String type,
            String id,
            String name,
            BigDecimal price) {

        if (type == null || type.isBlank()) {
            throw new InvalidMenuItemException(
                    "Menu item type cannot be empty."
            );
        }

        return switch (type.trim().toLowerCase()) {

            case "food" ->
                    new Food(id, name, price);

            case "drink" ->
                    new Drink(id, name, price);

            case "dessert" ->
                    new Dessert(id, name, price);

            default ->
                    throw new InvalidMenuItemException(
                            "Unknown menu item type: " + type
                    );
        };
    }
}