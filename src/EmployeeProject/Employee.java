package EmployeeProject;

abstract class Employee {
    // Abstract parent class that defines the structure for all employees
    protected String name;   // Employee name
    protected double salary; // Base salary or hourly rate

    // Constructor
    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    // Abstract method to calculate salary
    public abstract double calculateSalary();

    // Method to display employee details
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Calculated Salary: $" + calculateSalary());
    }
}
