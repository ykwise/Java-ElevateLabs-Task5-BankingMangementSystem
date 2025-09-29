# Java Banking System 🏦

A simple, console-based Java application that demonstrates fundamental Object-Oriented Programming (OOP) principles through a banking system model.

## ✨ Features

* **Inheritance:** A base `Banking` class provides core functionality to specialized account types.
* **Account Types:**
    * `SavingsAccount`
    * `CurrentAccount`
    
* **Core Operations:**
    * Deposit funds
    * Withdraw funds
    * Check balance
    * Apply interest (for Savings Account)
* **Loan Calculator:** A standalone `Loan` class to calculate Equated Monthly Installment (EMI).

## 🚀 How to Run

1.  **Compile the code:**
    Open your terminal, navigate to the `src` directory (or the directory containing the `.java` files), and run:
    ```sh
    javac com/ElevateLabs/task5/*.java
    ```

2.  **Run the application:**
    From the same directory, execute the main class:
    ```sh
    java com.ElevateLabs.task5.BankingSystem
    ```

## 📂 Code Structure

* `Banking.java`: The superclass containing common properties (`balance`, `pin`) and methods (`deposit`, `withdraw`).
* `SavingsAccount.java` / `CurrentAccount.java`: Subclasses that inherit from `Banking` and may have specialized features.
* `Loan.java`: A separate class for handling loan calculations.
* `BankingSystem.java`: The main driver class that creates objects and demonstrates the system's functionality.