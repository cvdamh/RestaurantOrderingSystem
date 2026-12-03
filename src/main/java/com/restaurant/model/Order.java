
package com.restaurant.model;

import com.restaurant.exception.InvalidOrderException;
import com.restaurant.exception.OrderOperationException;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Order {

    private final String id;
    private final Customer customer;
    private final List<OrderItem> items;
    private boolean cancelled;

    public Order(String id, Customer customer) {
        if (id == null || id.isBlank()) {
            throw new InvalidOrderException(
                "Order ID cannot be empty."
            );
        }

        if (customer == null) {
            throw new InvalidOrderException(
                "Customer cannot be null."
            );
        }

        this.id = id;
        this.customer = customer;
        this.items = new ArrayList<>();
        this.cancelled = false;
    }

    public void addItem(MenuItem menuItem, int quantity) {
        if (cancelled) {
            throw new OrderOperationException(
                "Cannot add items to a cancelled order."
            );
        }

        if (menuItem == null || quantity <= 0) {
            throw new InvalidOrderException(
                "Invalid menu item or quantity."
            );
        }

        items.add(new OrderItem(menuItem, quantity));
    }

    public void removeItem(MenuItem menuItem) {
        if (cancelled) {
            throw new OrderOperationException(
                "Cannot remove items from a cancelled order."
            );
        }

        if (menuItem == null) {
            throw new InvalidOrderException(
                "Menu item cannot be null."
            );
        }

        boolean removed = items.removeIf(
            item -> item.getMenuItem().equals(menuItem)
        );

        if (!removed) {
            throw new OrderOperationException(
                "Item not found in order."
            );
        }
    }

    public BigDecimal getTotal() {
        return items.stream()
                .map(OrderItem::getSubtotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public void cancel() {
        if (cancelled) {
            throw new OrderOperationException(
                "Order is already cancelled."
            );
        }

        cancelled = true;
    }

    public String getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public List<OrderItem> getItems() {
        return Collections.unmodifiableList(items);
    }

    public boolean isCancelled() {
        return cancelled;
    }
}
