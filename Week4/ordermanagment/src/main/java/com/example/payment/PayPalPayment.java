package com.example.payment;

public class PayPalPayment extends Payment {
    @Override
    public boolean pay(double amount) {
        if (!isValidAmount(amount)) {
            return false;
        }
        System.out.printf("[PAYMENT] Simulated PayPal payment: $%.2f%n", amount);
        return true;
    }
}
