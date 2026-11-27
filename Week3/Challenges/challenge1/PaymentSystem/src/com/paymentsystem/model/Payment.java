package com.paymentsystem.model;

public abstract class Payment {
    private double amount;

    public Payment(double amount) {
        if(amount <= 0) {
            throw new IllegalArgumentException("Invalid amount");
        }

        this.amount = amount;
    }

    public double getAmount() {
        return amount;
    }

    public abstract void processPayment();
}