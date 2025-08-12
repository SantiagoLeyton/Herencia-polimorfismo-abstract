package AnimalProject;

import java.util.Scanner;

public class MainAnimal {
    // This file contains the main method and user interaction via console
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Display menu for the user
        System.out.println("=== Animal Sound Program ===");
        System.out.println("Choose an animal to hear its sound:");
        System.out.println("1. Dog");
        System.out.println("2. Cat");
        System.out.println("3. Cow");
        System.out.print("Enter your choice: ");

        int choice = scanner.nextInt();
        Animal animal; // Polymorphic reference

        // Create the appropriate object depending on user input
        if (choice == 1) {
            animal = new Dog();
        } else if (choice == 2) {
            animal = new Cat();
        } else if (choice == 3) {
            animal = new Cow();
        } else {
            System.out.println("Invalid choice. Exiting program...");
            scanner.close();
            return;
        }

        // Display the sound using polymorphism
        System.out.println("\nSound:");
        animal.makeSound();

        scanner.close();
    }
}
/*
        +----------------+
        |   Animal       | <<abstract>>
        +----------------+
        | + makeSound()  | <<abstract>>
        +----------------+
        ^
        |
        +--------------+    +--------------+    +--------------+
        |    Dog       |    |    Cat       |    |    Cow       |
        +--------------+    +--------------+    +--------------+
        | + makeSound()|    | + makeSound()|    | + makeSound()|
        +--------------+    +--------------+    +--------------+
*/