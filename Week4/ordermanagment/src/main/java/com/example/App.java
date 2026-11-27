package com.example;

import com.example.model.Order;
import com.example.payment.CreditCardPayment;
import com.example.payment.PayPalPayment;
import com.example.repository.InMemoryOrderRepository;
import com.example.repository.OrderRepository;
import com.example.service.*;

public class App {
    public static void main(String[] args) {
        System.out.println("=== CREDIT CARD ===");
        OrderRepository repository = new InMemoryOrderRepository();
        OrderValidator validator = new OrderValidator();
        EmailService email = new EmailService();
        ShippingService shipping = new ShippingService();
        Logger logger = new Logger();

        // Las dependencias se eligen aqui, fuera de OrderService.
        OrderService cardService = new OrderService(validator, new CreditCardPayment(),
                repository, email, shipping, logger);
        Order order = new Order(1, "Victor", "victor@example.com", "Monterrey", 150);
        cardService.placeOrder(order);

        System.out.println("\n=== PAYPAL ===");
        // Cambia el metodo de pago sin modificar la clase OrderService.
        OrderService paypalService = new OrderService(validator, new PayPalPayment(),
                repository, email, shipping, logger);
        paypalService.placeOrder(new Order(2, "Juan", "juan@example.com", "Saltillo", 200));

        System.out.println("\n=== INVALID ORDER ===");
        cardService.placeOrder(new Order(3, "", "invalid", "", -50));

        System.out.println("\n=== DUPLICATE ORDER ===");
        cardService.placeOrder(order);

        System.out.println("\n=== SAVED ORDERS ===");
        for (Order savedOrder : repository.findAll()) {
            System.out.println(savedOrder);
        }
    }
}
