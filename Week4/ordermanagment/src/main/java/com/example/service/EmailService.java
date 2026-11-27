package com.example.service;

import com.example.model.Order;

public class EmailService {
    public void sendConfirmation(Order order) {
        System.out.println("[EMAIL] Simulated confirmation for order "
                + order.getId() + " to " + order.getEmail());
    }
}
