package BankProject;

import java.util.Scanner;

public class MainBank {
    // This file contains the main method and user interaction via console
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Bank Account Interest Calculator ===");
        System.out.println("Select account type:");
        System.out.println("1. Savings Account");
        System.out.println("2. Checking Account");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter account holder name: ");
        String accountHolder = scanner.next();

        System.out.print("Enter balance: ");
        double balance = scanner.nextDouble();

        BankAccount account; // Polymorphic reference

        if (choice == 1) {
            System.out.print("Enter annual interest rate (%): ");
            double interestRate = scanner.nextDouble();
            account = new SavingsAccount(accountHolder, balance, interestRate);

        } else if (choice == 2) {
            System.out.print("Enter monthly fee: ");
            double monthlyFee = scanner.nextDouble();
            account = new CheckingAccount(accountHolder, balance, monthlyFee);

        } else {
            System.out.println("Invalid choice. Exiting program...");
            scanner.close();
            return;
        }

        // Display account info and interest
        System.out.println("\nAccount Information:");
        account.displayAccountInfo();

        scanner.close();
    }
}