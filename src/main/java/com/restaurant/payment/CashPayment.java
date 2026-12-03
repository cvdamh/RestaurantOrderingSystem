package com.restaurant.payment;

import java.math.BigDecimal;

public class CashPayment extends Payment {

    public CashPayment(String paymentId, BigDecimal amount) {
        super(paymentId, amount);
    }

    @Override
    public boolean processPayment() {
        return true;
    }
}