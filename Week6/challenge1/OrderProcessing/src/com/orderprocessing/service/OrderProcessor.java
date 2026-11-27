package com.orderprocessing.service;

import com.orderprocessing.model.Order;
import com.orderprocessing.model.OrderResult;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class OrderProcessor {
    private static final BigDecimal MINIMUM_FOR_DISCOUNT = new BigDecimal("500.00");
    private static final BigDecimal DISCOUNT_RATE = new BigDecimal("0.10");

    public List<OrderResult> process(List<Order> orders) throws InterruptedException, ExecutionException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        try {
            List<Callable<OrderResult>> tasks = new ArrayList<>();
            for (Order order : orders) {
                tasks.add(() -> calculate(order));
            }

            List<OrderResult> results = new ArrayList<>();
            // invokeAll devuelve los resultados en el orden original de las tareas.
            for (Future<OrderResult> future : executor.invokeAll(tasks)) {
                results.add(future.get());
            }
            return results;
        } finally {
            executor.shutdownNow();
        }
    }

    private OrderResult calculate(Order order) {
        BigDecimal subtotal = order.getUnitPrice().multiply(BigDecimal.valueOf(order.getQuantity()));
        BigDecimal discount = new BigDecimal("0.00");
        if (subtotal.compareTo(MINIMUM_FOR_DISCOUNT) >= 0) {
            discount = subtotal.multiply(DISCOUNT_RATE).setScale(2, RoundingMode.HALF_UP);
        }
        return new OrderResult(order, subtotal, discount);
    }
}
