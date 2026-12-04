
package com.restaurant.service;

import com.restaurant.exception.OrderOperationException;
import com.restaurant.exception.PaymentException;
import com.restaurant.model.Customer;
import com.restaurant.model.MenuItem;
import com.restaurant.model.Order;
import com.restaurant.payment.Payment;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

public class OrderService {

    private final Map<String, Order> orders;
    private final Set<String> paidOrders;

    public OrderService() {
        this.orders = new HashMap<>();
        this.paidOrders = new HashSet<>();
    }

    public Order createOrder(String orderId, Customer customer) {
        if (orderId == null || orderId.isBlank()) {
            throw new OrderOperationException(
                    "Order ID cannot be empty."
            );
        }

        if (customer == null) {
            throw new OrderOperationException(
                    "Customer cannot be null."
            );
        }

        if (orders.containsKey(orderId)) {
            throw new OrderOperationException(
                    "An order with this ID already exists."
            );
        }

        Order order = new Order(orderId, customer);
        orders.put(orderId, order);

        return order;
    }

    public void addItemToOrder(
            String orderId,
            MenuItem menuItem,
            int quantity
    ) {
        Order order = findOrder(orderId);

        if (paidOrders.contains(orderId)) {
            throw new OrderOperationException(
                    "Cannot add items to an already paid order."
            );
        }

        if (order.isCancelled()) {
            throw new OrderOperationException(
                    "Cannot add items to a cancelled order."
            );
        }

        order.addItem(menuItem, quantity);
    }

    public void removeItemFromOrder(
            String orderId,
            MenuItem menuItem
    ) {
        Order order = findOrder(orderId);

        if (paidOrders.contains(orderId)) {
            throw new OrderOperationException(
                    "Cannot remove items from an already paid order."
            );
        }

        if (order.isCancelled()) {
            throw new OrderOperationException(
                    "Cannot remove items from a cancelled order."
            );
        }

        order.removeItem(menuItem);
    }

    public BigDecimal getOrderTotal(String orderId) {
        Order order = findOrder(orderId);
        return order.getTotal();
    }

    public void cancelOrder(String orderId) {
        Order order = findOrder(orderId);

        if (paidOrders.contains(orderId)) {
            throw new OrderOperationException(
                    "A paid order cannot be cancelled."
            );
        }

        order.cancel();
    }

    public void payOrder(String orderId, Payment payment) {
        Order order = findOrder(orderId);

        if (payment == null) {
            throw new PaymentException(
                    "Payment cannot be null."
            );
        }

        if (order.isCancelled()) {
            throw new PaymentException(
                    "A cancelled order cannot be paid."
            );
        }

        if (paidOrders.contains(orderId)) {
            throw new PaymentException(
                    "This order has already been paid."
            );
        }

        BigDecimal orderTotal = order.getTotal();

        if (orderTotal.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PaymentException(
                    "An empty order cannot be paid."
            );
        }

        if (payment.getAmount().compareTo(orderTotal) != 0) {
            throw new PaymentException(
                    "Payment amount must match the order total."
            );
        }

        if (!payment.processPayment()) {
            throw new PaymentException(
                    "Payment was unsuccessful."
            );
        }

        paidOrders.add(orderId);
    }

    public boolean isOrderPaid(String orderId) {
        findOrder(orderId);
        return paidOrders.contains(orderId);
    }

    public Order getOrder(String orderId) {
        return findOrder(orderId);
    }

    private Order findOrder(String orderId) {
        if (orderId == null || orderId.isBlank()) {
            throw new OrderOperationException(
                    "Order ID cannot be empty."
            );
        }

        Order order = orders.get(orderId);

        if (order == null) {
            throw new OrderOperationException(
                    "Order not found: " + orderId
            );
        }

        return order;
    }
}
