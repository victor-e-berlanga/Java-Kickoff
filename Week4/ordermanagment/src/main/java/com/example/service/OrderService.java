package com.example.service;

import com.example.model.Order;
import com.example.payment.PaymentMethod;
import com.example.repository.OrderRepository;

public class OrderService {
    private final OrderValidator validator;
    private final PaymentMethod payment;
    private final OrderRepository repository;
    private final EmailService email;
    private final ShippingService shipping;
    private final Logger logger;

    // Composicion: el servicio recibe los objetos que necesita para trabajar.
    public OrderService(OrderValidator validator, PaymentMethod payment,
            OrderRepository repository, EmailService email,
            ShippingService shipping, Logger logger) {
        this.validator = validator;
        this.payment = payment;
        this.repository = repository;
        this.email = email;
        this.shipping = shipping;
        this.logger = logger;
    }

    public boolean placeOrder(Order order) {
        if (!validator.validate(order)) {
            logger.log("Invalid order");
            return false;
        }
        // Comprobar antes de cobrar evita procesar dos veces el mismo ID.
        if (repository.findById(order.getId()) != null) {
            logger.log("Order ID already exists: " + order.getId());
            return false;
        }
        if (!payment.pay(order.getTotal())) {
            logger.log("Payment rejected for order " + order.getId());
            return false;
        }
        repository.save(order);
        shipping.ship(order);
        email.sendConfirmation(order);
        logger.log("Order " + order.getId() + " completed");
        return true;
    }
}
