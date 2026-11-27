package com.paymentsystem.model;

public class Developer extends Employee {
    public Developer(int id, String name, double salary) {
        super(id, name, "Development", salary);
    }

    @Override 
    public void work() {
        System.out.println(getName() + " is writing code");
    }
}
