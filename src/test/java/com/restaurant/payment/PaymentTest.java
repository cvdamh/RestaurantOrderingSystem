
package com.restaurant.payment;

import com.restaurant.exception.PaymentException;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    @Test
    void shouldCreateCashPayment() {
        CashPayment payment = new CashPayment(
                "P001",
                new BigDecimal("150.00")
        );

        assertEquals("P001", payment.getPaymentId());
        assertEquals(new BigDecimal("150.00"), payment.getAmount());
        assertTrue(payment.processPayment());
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(
                PaymentException.class,
                () -> new CashPayment("P002", BigDecimal.ZERO)
        );
    }

    @Test
    void shouldRejectNegativeAmount() {
        assertThrows(
                PaymentException.class,
                () -> new CashPayment("P003", new BigDecimal("-50.00"))
        );
    }

    @Test
    void shouldRejectNullAmount() {
        assertThrows(
                PaymentException.class,
                () -> new CashPayment("P004", null)
        );
    }

    @Test
    void shouldRejectEmptyPaymentId() {
        assertThrows(
                PaymentException.class,
                () -> new CashPayment("", new BigDecimal("100.00"))
        );
    }

    @Test
    void shouldCreateCardPayment() {
        CardPayment payment = new CardPayment(
                "P005",
                new BigDecimal("250.00"),
                "1234567812345678"
        );

        assertTrue(payment.processPayment());
        assertEquals(
                "************5678",
                payment.getCardNumber()
        );
    }

    @Test
    void shouldRejectInvalidCardNumber() {
        assertThrows(
                PaymentException.class,
                () -> new CardPayment(
                        "P006",
                        new BigDecimal("250.00"),
                        "12345"
                )
        );
    }

    @Test
    void shouldRejectNullCardNumber() {
        assertThrows(
                PaymentException.class,
                () -> new CardPayment(
                        "P007",
                        new BigDecimal("250.00"),
                        null
                )
        );
    }

    @Test
    void shouldCalculateCashChangeCorrectly() {
        CashPayment payment = new CashPayment(
                "P008",
                new BigDecimal("150.00"),
                new BigDecimal("200.00")
        );

        assertEquals(
                new BigDecimal("50.00"),
                payment.getChange()
        );

        assertTrue(payment.processPayment());
    }

    @Test
    void shouldRejectInsufficientCash() {
        assertThrows(
                PaymentException.class,
                () -> new CashPayment(
                        "P009",
                        new BigDecimal("150.00"),
                        new BigDecimal("100.00")
                )
        );
    }

    @Test
    void shouldRejectNullCashReceived() {
        assertThrows(
                PaymentException.class,
                () -> new CashPayment(
                        "P010",
                        new BigDecimal("150.00"),
                        null
                )
        );
    }

    @Test
    void shouldRejectCardNumberContainingLetters() {
        assertThrows(
                PaymentException.class,
                () -> new CardPayment(
                        "P011",
                        new BigDecimal("250.00"),
                        "123456781234567A"
                )
        );
    }
}
