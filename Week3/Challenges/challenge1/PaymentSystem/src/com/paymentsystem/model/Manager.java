package com.paymentsystem.model;

public class Manager extends Employee {
    public Manager(int id, String name, double salary) {
        super(id, name, "Managment", salary);
    }

    @Override 
    public void work() {
        System.out.println(getName() + " is managing the team");
    }
}
