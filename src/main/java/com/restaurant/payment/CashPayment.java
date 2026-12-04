
package com.restaurant.payment;

import com.restaurant.exception.PaymentException;
import java.math.BigDecimal;

public class CashPayment extends Payment {

    private final BigDecimal cashReceived;

    public CashPayment(String paymentId, BigDecimal amount) {
        this(paymentId, amount, amount);
    }

    public CashPayment(
            String paymentId,
            BigDecimal amount,
            BigDecimal cashReceived
    ) {
        super(paymentId, amount);

        if (cashReceived == null) {
            throw new PaymentException("Cash received cannot be null.");
        }

        if (cashReceived.compareTo(amount) < 0) {
            throw new PaymentException(
                "Cash received must be equal to or greater than the payment amount."
            );
        }

        this.cashReceived = cashReceived;
    }

    @Override
    public boolean processPayment() {
        return cashReceived.compareTo(getAmount()) >= 0;
    }

    public BigDecimal getCashReceived() {
        return cashReceived;
    }

    public BigDecimal getChange() {
        return cashReceived.subtract(getAmount());
    }
}
