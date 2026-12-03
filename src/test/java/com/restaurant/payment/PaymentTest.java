
package com.restaurant.payment;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    @Test
    void shouldCreateCashPayment() {
        Payment payment = new CashPayment(
            "P001",
            new BigDecimal("150")
        );

        assertEquals("P001", payment.getPaymentId());
        assertEquals(
            new BigDecimal("150"),
            payment.getAmount()
        );
        assertTrue(payment.processPayment());
    }

    @Test
    void shouldRejectZeroAmount() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new CashPayment(
                "P002",
                BigDecimal.ZERO
            )
        );
    }

    @Test
    void shouldCreateCardPayment() {
        CardPayment payment = new CardPayment(
            "P003",
            new BigDecimal("250"),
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
            IllegalArgumentException.class,
            () -> new CardPayment(
                "P004",
                new BigDecimal("250"),
                "12345"
            )
        );
    }
}
