package com.example.model;

public class Order {
    private final int id;
    private final String customerName;
    private final String email;
    private final String address;
    private final double total;

    public Order(int id, String customerName, String email, String address, double total) {
        this.id = id;
        this.customerName = customerName;
        this.email = email;
        this.address = address;
        this.total = total;
    }

    public int getId() {
        return id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public String getEmail() {
        return email;
    }

    public String getAddress() {
        return address;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return id + " - " + customerName + " - $" + total + " - " + address;
    }
}
