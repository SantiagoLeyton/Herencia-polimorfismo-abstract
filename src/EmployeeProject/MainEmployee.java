package EmployeeProject;

import java.util.Scanner;

public class MainEmployee {
    // This file contains the main method and user interaction via console
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Employee Salary Calculator ===");
        System.out.println("Select employee type:");
        System.out.println("1. Full-Time Employee");
        System.out.println("2. Part-Time Employee");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        Employee employee; // Polymorphic reference

        if (choice == 1) {
            // Full-Time Employee input
            System.out.print("Enter name: ");
            String name = scanner.next();
            System.out.print("Enter base salary: ");
            double baseSalary = scanner.nextDouble();
            System.out.print("Enter bonus: ");
            double bonus = scanner.nextDouble();
            employee = new FullTimeEmployee(name, baseSalary, bonus);

        } else if (choice == 2) {
            // Part-Time Employee input
            System.out.print("Enter name: ");
            String name = scanner.next();
            System.out.print("Enter hourly rate: ");
            double hourlyRate = scanner.nextDouble();
            System.out.print("Enter worked hours: ");
            int workedHours = scanner.nextInt();
            employee = new PartTimeEmployee(name, hourlyRate, workedHours);

        } else {
            System.out.println("Invalid choice. Exiting program...");
            scanner.close();
            return;
        }

        // Display employee details and calculated salary
        System.out.println("\nEmployee Information:");
        employee.displayInfo();

        scanner.close();
    }
}
/*
        +--------------------+
        |    Employee        | <<abstract>>
        +--------------------+
        | - name: String     |
        | - salary: double   |
        +--------------------+
        | + calculateBonus() | <<abstract>>
        +--------------------+
        ^
        |
        +--------------------+    +--------------------+
        |  Manager           |    |  Developer         |
        +--------------------+    +--------------------+
        | + calculateBonus() |    | + calculateBonus() |
        +--------------------+    +--------------------+
*/