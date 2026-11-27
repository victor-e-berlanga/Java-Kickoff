package com.paymentsystem.model;

public class BankAccount {
    private double balance;

    public BankAccount(double balance) {
        if(balance < 0) {
            throw new IllegalArgumentException("Invalid balance");
        }
        
        this.balance = balance;
    }
    
    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if(amount <= 0) {
            System.out.println("Invalid deposit amount");
            return;
        }

        balance += amount;
    }

    public void withdraw(double amount) {
        if(amount <= 0 || amount > balance) {
            System.out.println("Invalid withdrawal amount");
            return;
        }

        balance -= amount;
    }
}
