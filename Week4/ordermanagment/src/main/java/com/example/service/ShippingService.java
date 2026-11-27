package com.example.service;

import com.example.model.Order;

public class ShippingService {
    public void ship(Order order) {
        System.out.println("[SHIPPING] Simulated shipment for order "
                + order.getId() + " to " + order.getAddress());
    }
}
