package com.orderassessment.model;

import java.math.BigDecimal;

public class Order {
    public enum Category {
        REGULAR, MEMBER
    }

    private final String id;
    private final String customer;
    private final Category category;
    private final int quantity;
    private final BigDecimal unitPrice;

    public Order(String id, String customer, Category category, int quantity, BigDecimal unitPrice) {
        this.id = id;
        this.customer = customer;
        this.category = category;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
    }

    public String getId() {
        return id;
    }

    public String getCustomer() {
        return customer;
    }

    public Category getCategory() {
        return category;
    }

    public BigDecimal getSubtotal() {
        return unitPrice.multiply(BigDecimal.valueOf(quantity));
    }
}
