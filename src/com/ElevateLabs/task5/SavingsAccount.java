package com.ElevateLabs.task5;

public class SavingsAccount extends Banking {

    SavingsAccount(String accountNumber, double balance, int pin) {
        // Calling  the constructor of the parent class (Banking)
        super(accountNumber, balance, pin);
    }
    
    public void applyInterest(double annualRate) {
        double interest = getBalance() * (annualRate / 100);
        System.out.printf("\nApplying interest of %.2f...%n", interest);
        deposit(interest);
    }
}