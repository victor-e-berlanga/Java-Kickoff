package com.example.service;

import com.example.model.Order;

public class OrderValidator {
    public boolean validate(Order order) {
        if (order == null || order.getId() <= 0) {
            return false;
        }
        if (isBlank(order.getCustomerName()) || isBlank(order.getAddress())) {
            return false;
        }
        String email = order.getEmail();
        if (isBlank(email) || email.contains(" ")) {
            return false;
        }
        // Comprobacion basica para el ejercicio, no valida todas las reglas de email.
        int at = email.indexOf('@');
        if (at <= 0 || at != email.lastIndexOf('@') || at == email.length() - 1) {
            return false;
        }
        double total = order.getTotal();
        return total > 0 && !Double.isNaN(total) && !Double.isInfinite(total);
    }

    private boolean isBlank(String value) {
        return value == null || value.trim().isEmpty();
    }
}
