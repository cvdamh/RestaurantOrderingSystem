
package com.restaurant.service;

import com.restaurant.exception.MenuOperationException;
import com.restaurant.model.MenuItem;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MenuService {

    private final List<MenuItem> menuItems;

    public MenuService() {
        this.menuItems = new ArrayList<>();
    }

    public void addMenuItem(MenuItem menuItem) {
        if (menuItem == null) {
            throw new MenuOperationException("Menu item cannot be null.");
        }

        boolean alreadyExists = menuItems.stream()
                .anyMatch(item -> item.getId().equals(menuItem.getId()));

        if (alreadyExists) {
            throw new MenuOperationException(
                    "A menu item with this ID already exists."
            );
        }

        menuItems.add(menuItem);
    }

    public void removeMenuItem(String itemId) {
        if (itemId == null || itemId.isBlank()) {
            throw new MenuOperationException("Menu item ID cannot be empty.");
        }

        boolean removed = menuItems.removeIf(
                item -> item.getId().equals(itemId)
        );

        if (!removed) {
            throw new MenuOperationException(
                    "Menu item not found: " + itemId
            );
        }
    }

    public List<MenuItem> getMenu() {
        return Collections.unmodifiableList(menuItems);
    }
}
