package com.paymentsystem.model;

public class BankTransferPayment extends Payment{
    private BankAccount account;

    public BankTransferPayment(double amount, BankAccount account) {
        super(amount);
        this.account = account;
    }

    @Override 
    public void processPayment() {
        if(getAmount() > account.getBalance()) {
            System.out.println("Insufficient balance");
            return;
        }

        account.withdraw(getAmount());

        System.out.println("Transfer completed: $" + getAmount());
    }
}
