package com.ElevateLabs.task5;

public class Loan {
    private double loanAmount;
    private int loanTenureInYears;
    private double annualInterestRate;

    Loan(double loanAmount, int loanTenureInYears, double annualInterestRate) {
        this.loanAmount = loanAmount;
        this.loanTenureInYears = loanTenureInYears;
        this.annualInterestRate = annualInterestRate;
    }

    public double calculateEMI() {
        double monthlyRate = annualInterestRate / 12 / 100;
        int numberOfMonths = loanTenureInYears * 12;
        
        // EMI formula: P * r * (1+r)^n / ((1+r)^n - 1)
        double emi = (loanAmount * monthlyRate * Math.pow(1 + monthlyRate, numberOfMonths))
                   / (Math.pow(1 + monthlyRate, numberOfMonths) - 1);
        
        return emi;
    }
    
    @Override
    public String toString() {
        return String.format("Loan [Amount: %.2f, Tenure: %d years, Rate: %.2f%%]", 
                             loanAmount, loanTenureInYears, annualInterestRate);
    }
}