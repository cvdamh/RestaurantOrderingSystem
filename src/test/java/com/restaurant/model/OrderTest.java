
package com.restaurant.model;

import com.restaurant.exception.InvalidOrderException;
import com.restaurant.exception.OrderOperationException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderTest {

    private Customer createCustomer() {
        return new Customer(
                "C001",
                "Ali Yilmaz",
                "ali@example.com"
        );
    }

    private Food createFood() {
        return new Food(
                "F001",
                "Burger",
                new BigDecimal("150.00")
        );
    }

    @Test
    void shouldCreateOrderSuccessfully() {
        Order order = new Order("O001", createCustomer());

        assertEquals("O001", order.getId());
        assertEquals("Ali Yilmaz", order.getCustomer().getName());
        assertFalse(order.isCancelled());
        assertTrue(order.getItems().isEmpty());
    }

    @Test
    void shouldRejectEmptyOrderId() {
        assertThrows(
                InvalidOrderException.class,
                () -> new Order("", createCustomer())
        );
    }

    @Test
    void shouldRejectNullCustomer() {
        assertThrows(
                InvalidOrderException.class,
                () -> new Order("O001", null)
        );
    }

    @Test
    void shouldAddItemSuccessfully() {
        Order order = new Order("O001", createCustomer());

        order.addItem(createFood(), 2);

        assertEquals(1, order.getItems().size());
        assertEquals(2, order.getItems().get(0).getQuantity());
    }

    @Test
    void shouldRejectNullItem() {
        Order order = new Order("O001", createCustomer());

        assertThrows(
                InvalidOrderException.class,
                () -> order.addItem(null, 1)
        );
    }

    @Test
    void shouldRemoveItemSuccessfully() {
        Order order = new Order("O001", createCustomer());
        Food food = createFood();

        order.addItem(food, 2);
        order.removeItem(food);

        assertTrue(order.getItems().isEmpty());
    }

    @Test
    void shouldThrowExceptionWhenRemovingNonExistingItem() {
        Order order = new Order("O001", createCustomer());

        assertThrows(
                OrderOperationException.class,
                () -> order.removeItem(createFood())
        );
    }

    @Test
    void shouldCalculateTotalCorrectly() {
        Order order = new Order("O001", createCustomer());

        order.addItem(createFood(), 2);

        Drink drink = new Drink(
                "D001",
                "Cola",
                new BigDecimal("50.00")
        );

        order.addItem(drink, 1);

        assertEquals(
                new BigDecimal("350.00"),
                order.getTotal()
        );
    }

    @Test
    void shouldCancelOrderSuccessfully() {
        Order order = new Order("O001", createCustomer());

        order.cancel();

        assertTrue(order.isCancelled());
    }

    @Test
    void shouldNotCancelAlreadyCancelledOrder() {
        Order order = new Order("O001", createCustomer());

        order.cancel();

        assertThrows(
                OrderOperationException.class,
                order::cancel
        );
    }

    @Test
    void shouldNotAllowAddingItemToCancelledOrder() {
        Order order = new Order("O001", createCustomer());

        order.cancel();

        assertThrows(
                OrderOperationException.class,
                () -> order.addItem(createFood(), 1)
        );
    }

    @Test
    void shouldNotAllowRemovingItemFromCancelledOrder() {
        Order order = new Order("O001", createCustomer());
        Food food = createFood();

        order.addItem(food, 1);
        order.cancel();

        assertThrows(
                OrderOperationException.class,
                () -> order.removeItem(food)
        );
    }

    @Test
    void shouldRejectZeroQuantityWhenAddingItem() {
        Order order = new Order("O001", createCustomer());

        assertThrows(
                InvalidOrderException.class,
                () -> order.addItem(createFood(), 0)
        );
    }

    @Test
    void shouldRejectNegativeQuantityWhenAddingItem() {
        Order order = new Order("O001", createCustomer());

        assertThrows(
                InvalidOrderException.class,
                () -> order.addItem(createFood(), -1)
        );
    }

    @Test
    void shouldRejectNullItemWhenRemoving() {
        Order order = new Order("O001", createCustomer());

        assertThrows(
                InvalidOrderException.class,
                () -> order.removeItem(null)
        );
    }

    @Test
    void shouldNotAllowExternalModificationOfItems() {
        Order order = new Order("O001", createCustomer());

        assertThrows(
                UnsupportedOperationException.class,
                () -> order.getItems().add(
                        new OrderItem(createFood(), 1)
                )
        );
    }
}
