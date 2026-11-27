package com.orderprocessing.model;

import java.math.BigDecimal;

public class Order {
    private final String id;
    private final String customer;
    private final int quantity;
    private final BigDecimal unitPrice;

    public Order(String id, String customer, int quantity, BigDecimal unitPrice) {
        this.id = id;
        this.customer = customer;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public int getQuantity() {
        return quantity;
    }

    public BigDecimal getUnitPrice() {
        return unitPrice;
    }
}
