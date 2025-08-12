package VehicleProject;

class Car extends Vehicle {
    // Subclass representing a car
    // Constructor
    public Car(double distance, double fuelUsed) {
        super(distance, fuelUsed);
    }

    // Implement the abstract method
    @Override
    public double calculateFuelConsumption() {
        // Returns kilometers per liter
        return distance / fuelUsed;
    }
}
