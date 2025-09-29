package com.ElevateLabs.task5;

public class CurrentAccount extends Banking {

    CurrentAccount(String accountNumber, double balance, int pin) {
        // Calling the constructor of the parent class (Banking)
        super(accountNumber, balance, pin);
    }
}