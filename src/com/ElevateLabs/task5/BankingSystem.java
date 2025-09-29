package com.ElevateLabs.task5;

public class BankingSystem {
    public static void main(String[] args) {
        // Create instances of different account types
        SavingsAccount saving = new SavingsAccount("SA-12345", 70000.00, 4343);
        CurrentAccount current = new CurrentAccount("CA-67890", 50000.00, 1234);
        Loan loan = new Loan(50000.00, 10, 8.0);

        System.out.println("---  Welcome to the Banking System! ---");

        // --- Demonstrate Savings Account Operations ---
        System.out.println("\n--- Savings Account Operations ---");
        System.out.println("\nInitial State: " + saving);
        saving.deposit(5000); // Deposit money
        saving.withdraw(15000); // Withdraw money
        saving.withdraw(70000); // Attempt to withdraw more than the balance
        saving.applyInterest(5.0); // Apply 5% annual interest
        System.out.println("\nFinal Balance: " + saving.getBalance());

        // --- Demonstrate Current Account Operations ---
        System.out.println("\n--- Current Account Operations ---");
        System.out.println("Initial State: " + current);
        current.deposit(10000);
        current.withdraw(65000); // This will fail
        System.out.println("Final Balance: " + current.getBalance());

        // --- Demonstrate Loan Calculation ---
        System.out.println("\n--- Loan EMI Calculation ---");
        System.out.println(loan);
        double monthlyPayment = loan.calculateEMI();
        System.out.printf("Your calculated monthly EMI is: %.2f%n", monthlyPayment);
    }
}