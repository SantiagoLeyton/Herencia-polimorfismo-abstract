package VehicleProject;

import java.util.Scanner;

public class MainVehicle {
    // This file contains the main method and user interaction via console
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Vehicle Fuel Consumption Calculator ===");
        System.out.println("Select vehicle type:");
        System.out.println("1. Car");
        System.out.println("2. Motorcycle");
        System.out.println("3. Truck");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        System.out.print("Enter distance traveled (km): ");
        double distance = scanner.nextDouble();
        System.out.print("Enter fuel used (liters): ");
        double fuelUsed = scanner.nextDouble();

        Vehicle vehicle; // Polymorphic reference

        if (choice == 1) {
            vehicle = new Car(distance, fuelUsed);
        } else if (choice == 2) {
            vehicle = new Motorcycle(distance, fuelUsed);
        } else if (choice == 3) {
            vehicle = new Truck(distance, fuelUsed);
        } else {
            System.out.println("Invalid choice. Exiting program...");
            scanner.close();
            return;
        }

        // Display fuel consumption
        System.out.println("\nFuel consumption: " + vehicle.calculateFuelConsumption() + " km/l");

        scanner.close();
    }
}

/*
        +-------------------------------+
        |          Vehicle              | <<abstract>>
        +-------------------------------+
        | - distance: double            |
        | - fuelUsed: double            |
        +-------------------------------+
        | + calculateFuelConsumption()  | <<abstract>>
        +-------------------------------+
        ^
        |-----------|-----------|
        |           |           |
        +--------------+ +--------------+ +--------------+
        |    Car       | | Motorcycle   | |   Truck      |
        +--------------+ +--------------+ +--------------+
        | + calculateFuelConsumption()  |
        +--------------+ +--------------+ +--------------+
*/