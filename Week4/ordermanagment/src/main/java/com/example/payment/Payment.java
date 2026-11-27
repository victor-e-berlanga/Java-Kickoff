package com.example.payment;

public abstract class Payment implements PaymentMethod {
    protected boolean isValidAmount(double amount) {
        return amount > 0 && !Double.isNaN(amount) && !Double.isInfinite(amount);
    }

    @Override
    public abstract boolean pay(double amount);
}
