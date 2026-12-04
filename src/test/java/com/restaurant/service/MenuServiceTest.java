
package com.restaurant.service;

import com.restaurant.exception.MenuOperationException;
import com.restaurant.model.Food;
import com.restaurant.model.MenuItem;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class MenuServiceTest {

    @Test
    void shouldAddMenuItemSuccessfully() {
        MenuService menuService = new MenuService();

        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        menuService.addMenuItem(food);

        assertEquals(1, menuService.getMenu().size());
        assertEquals("Burger", menuService.getMenu().get(0).getName());
    }

    @Test
    void shouldRejectNullMenuItem() {
        MenuService menuService = new MenuService();

        assertThrows(
                MenuOperationException.class,
                () -> menuService.addMenuItem(null)
        );
    }

    @Test
    void shouldRejectDuplicateMenuItemId() {
        MenuService menuService = new MenuService();

        Food firstFood = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        Food secondFood = new Food(
                "F001",
                "Pizza",
                new BigDecimal("200.00")
        );

        menuService.addMenuItem(firstFood);

        assertThrows(
                MenuOperationException.class,
                () -> menuService.addMenuItem(secondFood)
        );
    }

    @Test
    void shouldRemoveMenuItemSuccessfully() {
        MenuService menuService = new MenuService();

        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        menuService.addMenuItem(food);
        menuService.removeMenuItem("F001");

        assertTrue(menuService.getMenu().isEmpty());
    }

    @Test
    void shouldRejectEmptyMenuItemIdWhenRemoving() {
        MenuService menuService = new MenuService();

        assertThrows(
                MenuOperationException.class,
                () -> menuService.removeMenuItem("")
        );
    }

    @Test
    void shouldRejectNullMenuItemIdWhenRemoving() {
        MenuService menuService = new MenuService();

        assertThrows(
                MenuOperationException.class,
                () -> menuService.removeMenuItem(null)
        );
    }

    @Test
    void shouldRejectWhitespaceMenuItemIdWhenRemoving() {
        MenuService menuService = new MenuService();

        assertThrows(
                MenuOperationException.class,
                () -> menuService.removeMenuItem("   ")
        );
    }

    @Test
    void shouldThrowExceptionWhenRemovingNonExistingItem() {
        MenuService menuService = new MenuService();

        assertThrows(
                MenuOperationException.class,
                () -> menuService.removeMenuItem("F999")
        );
    }

    @Test
    void shouldReturnEmptyMenuInitially() {
        MenuService menuService = new MenuService();

        assertTrue(menuService.getMenu().isEmpty());
    }

    @Test
    void shouldReturnUnmodifiableMenu() {
        MenuService menuService = new MenuService();

        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        menuService.addMenuItem(food);

        List<MenuItem> menu = menuService.getMenu();

        assertThrows(
                UnsupportedOperationException.class,
                () -> menu.add(food)
        );
    }
}
