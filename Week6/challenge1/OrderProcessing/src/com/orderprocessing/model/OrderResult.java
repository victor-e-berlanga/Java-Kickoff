package com.orderprocessing.model;

import java.math.BigDecimal;

public class OrderResult {
    private final Order order;
    private final BigDecimal subtotal;
    private final BigDecimal discount;

    public OrderResult(Order order, BigDecimal subtotal, BigDecimal discount) {
        this.order = order;
        this.subtotal = subtotal;
        this.discount = discount;
    }

    public Order getOrder() {
        return order;
    }

    public BigDecimal getSubtotal() {
        return subtotal;
    }

    public BigDecimal getDiscount() {
        return discount;
    }

    public BigDecimal getTotal() {
        return subtotal.subtract(discount);
    }
}
