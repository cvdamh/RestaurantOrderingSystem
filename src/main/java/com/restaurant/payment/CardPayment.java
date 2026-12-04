
package com.restaurant.payment;

import com.restaurant.exception.PaymentException;
import java.math.BigDecimal;

public class CardPayment extends Payment {

    private final String cardNumber;

    public CardPayment(
            String paymentId,
            BigDecimal amount,
            String cardNumber
    ) {
        super(paymentId, amount);

        if (cardNumber == null || !cardNumber.matches("\\d{16}")) {
            throw new PaymentException(
                    "Card number must contain exactly 16 digits."
            );
        }

        this.cardNumber = cardNumber;
    }

    @Override
    public boolean processPayment() {
        return true;
    }

    public String getCardNumber() {
        return "************" + cardNumber.substring(12);
    }
}
