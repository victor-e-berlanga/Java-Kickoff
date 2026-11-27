package com.example.payment;

public class CreditCardPayment extends Payment {
    @Override
    public boolean pay(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        System.out.printf("[PAYMENT] Simulated credit card payment: $%.2f%n", amount);
        return true;
    }
}
