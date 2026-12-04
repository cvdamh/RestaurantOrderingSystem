
package com.restaurant.service;

import com.restaurant.exception.OrderOperationException;
import com.restaurant.exception.PaymentException;
import com.restaurant.model.Customer;
import com.restaurant.model.Food;
import com.restaurant.model.Order;
import com.restaurant.payment.CardPayment;
import com.restaurant.payment.CashPayment;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {

    private Customer createCustomer() {
        return new Customer(
                "C001",
                "John",
                "john@example.com"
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
        OrderService service = new OrderService();

        Order order = service.createOrder("O001", createCustomer());

        assertNotNull(order);
        assertEquals("O001", order.getId());
    }

    @Test
    void shouldRejectEmptyOrderId() {
        OrderService service = new OrderService();

        assertThrows(
                OrderOperationException.class,
                () -> service.createOrder("", createCustomer())
        );
    }

    @Test
    void shouldRejectNullCustomer() {
        OrderService service = new OrderService();

        assertThrows(
                OrderOperationException.class,
                () -> service.createOrder("O001", null)
        );
    }

    @Test
    void shouldAddItemToOrderSuccessfully() {
        OrderService service = new OrderService();
        Food food = createFood();

        service.createOrder("O001", createCustomer());
        service.addItemToOrder("O001", food, 2);

        assertEquals(
                new BigDecimal("300.00"),
                service.getOrderTotal("O001")
        );
    }

    @Test
    void shouldRemoveItemFromOrderSuccessfully() {
        OrderService service = new OrderService();
        Food food = createFood();

        service.createOrder("O001", createCustomer());
        service.addItemToOrder("O001", food, 1);
        service.removeItemFromOrder("O001", food);

        assertEquals(
                BigDecimal.ZERO,
                service.getOrderTotal("O001")
        );
    }

    @Test
    void shouldThrowExceptionWhenOrderDoesNotExist() {
        OrderService service = new OrderService();

        assertThrows(
                OrderOperationException.class,
                () -> service.getOrder("O999")
        );
    }

    @Test
    void shouldCancelOrderSuccessfully() {
        OrderService service = new OrderService();

        service.createOrder("O001", createCustomer());
        service.cancelOrder("O001");

        assertTrue(service.getOrder("O001").isCancelled());
    }

    @Test
    void shouldRejectEmptyOrderIdWhenSearching() {
        OrderService service = new OrderService();

        assertThrows(
                OrderOperationException.class,
                () -> service.getOrder("")
        );
    }

    @Test
    void shouldPayOrderWithCashSuccessfully() {
        OrderService service = new OrderService();
        Food food = createFood();

        service.createOrder("O001", createCustomer());
        service.addItemToOrder("O001", food, 1);

        CashPayment payment = new CashPayment(
                "P001",
                new BigDecimal("150.00")
        );

        service.payOrder("O001", payment);

        assertTrue(service.isOrderPaid("O001"));
    }

    @Test
    void shouldPayOrderWithCardSuccessfully() {
        OrderService service = new OrderService();
        Food food = createFood();

        service.createOrder("O001", createCustomer());
        service.addItemToOrder("O001", food, 1);

        CardPayment payment = new CardPayment(
                "P002",
                new BigDecimal("150.00"),
                "1234567812345678"
        );

        service.payOrder("O001", payment);

        assertTrue(service.isOrderPaid("O001"));
    }

    @Test
    void shouldRejectPaymentWithWrongAmount() {
        OrderService service = new OrderService();
        Food food = createFood();

        service.createOrder("O001", createCustomer());
        service.addItemToOrder("O001", food, 1);

        CashPayment payment = new CashPayment(
                "P003",
                new BigDecimal("100.00")
        );

        assertThrows(
                PaymentException.class,
                () -> service.payOrder("O001", payment)
        );
    }

    @Test
    void shouldRejectNullPayment() {
        OrderService service = new OrderService();

        service.createOrder("O001", createCustomer());

        assertThrows(
                PaymentException.class,
                () -> service.payOrder("O001", null)
        );
    }

    @Test
    void shouldReturnFalseWhenOrderIsNotPaid() {
        OrderService service = new OrderService();

        service.createOrder("O001", createCustomer());

        assertFalse(service.isOrderPaid("O001"));
    }

    // New tests

    @Test
    void shouldMarkOrderAsPaidAfterSuccessfulPayment() {
        OrderService service = new OrderService();

        service.createOrder("O001", createCustomer());
        service.addItemToOrder("O001", createFood(), 1);

        CashPayment payment = new CashPayment(
                "P004",
                new BigDecimal("150.00")
        );

        service.payOrder("O001", payment);

        assertTrue(service.isOrderPaid("O001"));
    }

    @Test
    void shouldRejectPayingOrderTwice() {
        OrderService service = new OrderService();

        service.createOrder("O001", createCustomer());
        service.addItemToOrder("O001", createFood(), 1);

        CashPayment firstPayment = new CashPayment(
                "P005",
                new BigDecimal("150.00")
        );

        CashPayment secondPayment = new CashPayment(
                "P006",
                new BigDecimal("150.00")
        );

        service.payOrder("O001", firstPayment);

        assertThrows(
                PaymentException.class,
                () -> service.payOrder("O001", secondPayment)
        );
    }

    @Test
    void shouldRejectPaymentForCancelledOrder() {
        OrderService service = new OrderService();

        service.createOrder("O001", createCustomer());
        service.cancelOrder("O001");

        CashPayment payment = new CashPayment(
                "P007",
                new BigDecimal("150.00")
        );

        assertThrows(
                PaymentException.class,
                () -> service.payOrder("O001", payment)
        );
    }
}
