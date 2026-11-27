package com.example.payment;

public interface PaymentMethod {
    // Devuelve true si el pago fue aprobado; false si fue rechazado.
    boolean pay(double amount);
}
