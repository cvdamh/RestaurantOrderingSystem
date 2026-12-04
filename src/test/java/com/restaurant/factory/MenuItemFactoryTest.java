package com.restaurant.factory;

import com.restaurant.model.*;
import com.restaurant.exception.InvalidMenuItemException;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemFactoryTest {

    @Test
    void shouldCreateFood() {
        MenuItem item = MenuItemFactory.createMenuItem(
                "food", "1", "Burger", new BigDecimal("150")
        );

        assertInstanceOf(Food.class, item);
    }

    @Test
    void shouldCreateDrink() {
        MenuItem item = MenuItemFactory.createMenuItem(
                "drink", "2", "Cola", new BigDecimal("50")
        );

        assertInstanceOf(Drink.class, item);
    }

    @Test
    void shouldCreateDessert() {
        MenuItem item = MenuItemFactory.createMenuItem(
                "dessert", "3", "Cake", new BigDecimal("80")
        );

        assertInstanceOf(Dessert.class, item);
    }

    @Test
    void shouldThrowExceptionForInvalidType() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> MenuItemFactory.createMenuItem(
                        "pizza", "4", "Pizza", new BigDecimal("200")
                )
        );
    }

    @Test
    void shouldThrowExceptionForNullType() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> MenuItemFactory.createMenuItem(
                        null, "4", "Pizza", new BigDecimal("200")
                )
        );
    }

    @Test
    void shouldThrowExceptionForEmptyType() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> MenuItemFactory.createMenuItem(
                        "", "4", "Pizza", new BigDecimal("200")
                )
        );
    }

    @Test
    void shouldThrowExceptionForBlankType() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> MenuItemFactory.createMenuItem(
                        "   ", "4", "Pizza", new BigDecimal("200")
                )
        );
    }
}