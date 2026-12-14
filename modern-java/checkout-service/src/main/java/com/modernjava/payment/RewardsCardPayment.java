package com.modernjava.payment;

import com.modernjava.domain.Card;
import com.modernjava.domain.PaymentResponse;

public final class RewardsCardPayment extends PaymentGateway {
    @Override
    public PaymentResponse makePayment(Card card, double amount) {
        IO.println("Making payment using Rewards Card for amount: " + amount);
        return PaymentResponse.SUCCESS;
    }
}
