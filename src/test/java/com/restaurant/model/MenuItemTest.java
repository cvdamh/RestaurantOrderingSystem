package com.restaurant.model;

import com.restaurant.exception.InvalidMenuItemException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class MenuItemTest {

    @Test
    void shouldConsiderFoodItemsWithSameIdEqual() {
        Food first = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        Food second = new Food(
                "F001",
                "Different Burger",
                new BigDecimal("200.00")
        );

        assertEquals(first, second);
    }

    @Test
    void shouldNotConsiderDifferentItemTypesEqual() {
        Food food = new Food(
                "001",
                "Burger",
                new BigDecimal("150.00")
        );

        Drink drink = new Drink(
                "001",
                "Cola",
                new BigDecimal("50.00")
        );

        assertNotEquals(food, drink);
    }

    @Test
    void shouldReturnSameHashCodeForEqualItems() {
        Food first = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        Food second = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        assertEquals(first.hashCode(), second.hashCode());
    }

    @Test
    void shouldNotConsiderItemEqualToNull() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        assertNotEquals(food, null);
    }

    @Test
    void shouldRejectEmptyMenuItemId() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> new Food(
                        "",
                        "Burger",
                        new BigDecimal("150.00")
                )
        );
    }

    @Test
    void shouldRejectNullMenuItemId() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> new Food(
                        null,
                        "Burger",
                        new BigDecimal("150.00")
                )
        );
    }

    @Test
    void shouldRejectEmptyMenuItemName() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> new Food(
                        "F001",
                        "",
                        new BigDecimal("150.00")
                )
        );
    }

    @Test
    void shouldRejectNullMenuItemName() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> new Food(
                        "F001",
                        null,
                        new BigDecimal("150.00")
                )
        );
    }

    @Test
    void shouldRejectNegativePrice() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> new Food(
                        "F001",
                        "Burger",
                        new BigDecimal("-10.00")
                )
        );
    }

    @Test
    void shouldRejectNullPrice() {
        assertThrows(
                InvalidMenuItemException.class,
                () -> new Food(
                        "F001",
                        "Burger",
                        null
                )
        );
    }
}