package ShapeProject;

import java.util.Scanner;

public class MainShape {
    // This file contains the main method and user interaction via console
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== Shape Area Calculator ===");
        System.out.println("Select shape type:");
        System.out.println("1. Circle");
        System.out.println("2. Rectangle");
        System.out.println("3. Triangle");
        System.out.print("Enter your choice: ");
        int choice = scanner.nextInt();

        Shape shape; // Polymorphic reference

        if (choice == 1) {
            // Circle input
            System.out.print("Enter radius: ");
            double radius = scanner.nextDouble();
            shape = new Circle(radius);

        } else if (choice == 2) {
            // Rectangle input
            System.out.print("Enter width: ");
            double width = scanner.nextDouble();
            System.out.print("Enter height: ");
            double height = scanner.nextDouble();
            shape = new Rectangle(width, height);

        } else if (choice == 3) {
            // Triangle input
            System.out.print("Enter base: ");
            double base = scanner.nextDouble();
            System.out.print("Enter height: ");
            double height = scanner.nextDouble();
            shape = new Triangle(base, height);

        } else {
            System.out.println("Invalid choice. Exiting program...");
            scanner.close();
            return;
        }

        // Display area
        System.out.println("\nThe area of the selected shape is: " + shape.calculateArea());

        scanner.close();
    }
}
/*
        +----------------------+
        |      Shape           | <<abstract>>
        +----------------------+
        | + calculateArea()    | <<abstract>>
        +----------------------+
        ^
        |-----------|-----------|
        |           |           |
        +--------------+ +--------------+ +--------------+
        |   Circle     | |  Rectangle   | |  Triangle    |
        +--------------+ +--------------+ +--------------+
        | - radius     | | - width      | | - base       |
        |              | | - height     | | - height     |
        | + calculateArea() | + calculateArea() | + calculateArea() |
        +--------------+ +--------------+ +--------------+
*/