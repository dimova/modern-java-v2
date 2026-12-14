package com.modernjava.payment;

public class PaymentFactory {
    public static PaymentGateway getPaymentGateway(String cardType) {
        return switch (cardType) {
            case "CREDIT" -> new CreditCardPayment();
            case "DEBIT" -> new DebitCardPayment();
            case "REWARDS" -> new RewardsCardPayment();
            default -> throw new IllegalArgumentException("Invalid card type: " + cardType);
        };
    }
}
