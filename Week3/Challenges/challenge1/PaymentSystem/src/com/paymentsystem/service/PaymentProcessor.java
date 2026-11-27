package com.paymentsystem.service;

import com.paymentsystem.model.Payment;;

public class PaymentProcessor {
    public void process(Payment payment) {
        payment.processPayment();
    }
}
