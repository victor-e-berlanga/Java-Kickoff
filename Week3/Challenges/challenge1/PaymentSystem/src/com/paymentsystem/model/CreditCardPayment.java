package com.paymentsystem.model;

public class CreditCardPayment extends Payment {
    private String cardNumber;

    public CreditCardPayment(double amount, String cardNumber) {
        super(amount);
        this.cardNumber = cardNumber;
    }

    private String censorCardNumber(String cardNumber) {
        return cardNumber.replaceAll(".(?=.{4})", "*");
    }
    
    @Override
    public void processPayment() {
        String censoredCardNumber = censorCardNumber(cardNumber);
        System.out.println("Sent $" + getAmount() + " to " + censoredCardNumber);
    }
}
