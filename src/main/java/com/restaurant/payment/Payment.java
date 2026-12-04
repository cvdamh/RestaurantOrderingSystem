
package com.restaurant.payment;

import com.restaurant.exception.PaymentException;
import java.math.BigDecimal;

public abstract class Payment {

    private final String paymentId;
    private final BigDecimal amount;

    public Payment(String paymentId, BigDecimal amount) {

        if (paymentId == null || paymentId.isBlank()) {
            throw new PaymentException("Payment ID cannot be empty.");
        }

        if (amount == null || amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new PaymentException("Payment amount must be greater than zero.");
        }

        this.paymentId = paymentId;
        this.amount = amount;
    }

    public abstract boolean processPayment();

    public String getPaymentId() {
        return paymentId;
    }

    public BigDecimal getAmount() {
        return amount;
    }
}
