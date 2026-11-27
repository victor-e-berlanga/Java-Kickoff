package com.orderassessment.service;

import com.orderassessment.model.Order;
import com.orderassessment.model.ProcessedOrder;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class DiscountCalculator {
    private static final BigDecimal MEMBER_RATE = new BigDecimal("0.05");

    public ProcessedOrder apply(Order order) {
        BigDecimal discount = new BigDecimal("0.00");
        if (order.getCategory() == Order.Category.MEMBER) {
            discount = order.getSubtotal().multiply(MEMBER_RATE).setScale(2, RoundingMode.HALF_UP);
        }
        return new ProcessedOrder(order, discount);
    }
}
