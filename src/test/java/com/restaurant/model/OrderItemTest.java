package com.restaurant.model;

import com.restaurant.exception.InvalidOrderException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderItemTest {

    @Test
    void shouldCreateOrderItemSuccessfully() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        OrderItem item = new OrderItem(food, 2);

        assertEquals(food, item.getMenuItem());
        assertEquals(2, item.getQuantity());
    }

    @Test
    void shouldRejectNullMenuItem() {
        assertThrows(
                InvalidOrderException.class,
                () -> new OrderItem(null, 2)
        );
    }

    @Test
    void shouldRejectInvalidQuantity() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        assertThrows(
                InvalidOrderException.class,
                () -> new OrderItem(food, 0)
        );
    }

    @Test
    void shouldRejectNegativeQuantity() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        assertThrows(
                InvalidOrderException.class,
                () -> new OrderItem(food, -1)
        );
    }

    @Test
    void shouldCalculateSubtotalCorrectly() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        OrderItem item = new OrderItem(food, 2);

        assertEquals(
                new BigDecimal("300.00"),
                item.getSubtotal()
        );
    }

    @Test
    void shouldUpdateQuantitySuccessfully() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        OrderItem item = new OrderItem(food, 2);

        item.setQuantity(3);

        assertEquals(3, item.getQuantity());
        assertEquals(
                new BigDecimal("450.00"),
                item.getSubtotal()
        );
    }

    @Test
    void shouldRejectInvalidQuantityWhenUpdating() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        OrderItem item = new OrderItem(food, 2);

        assertThrows(
                InvalidOrderException.class,
                () -> item.setQuantity(-1)
        );
    }

    @Test
    void shouldRejectZeroQuantityWhenUpdating() {
        Food food = new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );

        OrderItem item = new OrderItem(food, 2);

        assertThrows(
                InvalidOrderException.class,
                () -> item.setQuantity(0)
        );
    }
}