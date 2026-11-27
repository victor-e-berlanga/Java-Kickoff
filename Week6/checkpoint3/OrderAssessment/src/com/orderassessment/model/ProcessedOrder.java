package com.orderassessment.model;

import java.math.BigDecimal;

public class ProcessedOrder {
    private final Order order;
    private final BigDecimal discount;

    public ProcessedOrder(Order order, BigDecimal discount) {
        this.order = order;
        this.discount = discount;
    }

    public Order getOrder() {
        return order;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public BigDecimal getTotal() {
        return order.getSubtotal().subtract(discount);
    }
}
