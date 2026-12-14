package com.modernjava.payment;

import com.modernjava.domain.Card;
import com.modernjava.domain.PaymentResponse;

public final class CreditCardPayment extends PaymentGateway {
    @Override
    public PaymentResponse makePayment(Card card, double amount) {
        IO.println("Making payment using Credit Card for amount: " + amount);
        return PaymentResponse.SUCCESS;
    }
}
