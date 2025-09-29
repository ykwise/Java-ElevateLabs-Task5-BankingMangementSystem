package com.ElevateLabs.task5;

public class Banking {
    private String accountNumber;
    private double balance;
    private int pin;

    Banking(String accountNumber, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        this.pin = pin;
    }

    public void withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            System.out.println("\nWithdrawal of " + amount + " successful. New balance: " + balance);
        } else {
            System.out.println("\nWithdrawal failed. Insufficient funds or invalid amount.");
        }
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("\nDeposit of " + amount + " successful. New balance: " + balance);
        } else {
            System.out.println("Deposit failed. Amount must be positive.");
        }
    }

    public double getBalance() {
        return balance;
    }

    public void changePin(int newPin) {
        this.pin = newPin;
        System.out.println("PIN has been changed successfully.");
    }
    
    @Override
    public String toString() {
        return String.format("Account [Number: %s, Balance: %.2f]", accountNumber, balance);
    }
}