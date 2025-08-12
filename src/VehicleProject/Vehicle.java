package VehicleProject;

abstract class Vehicle {
    // Abstract parent class representing a vehicle
    protected double distance;      // Distance traveled in kilometers
    protected double fuelUsed;      // Fuel used in liters

    // Constructor
    public Vehicle(double distance, double fuelUsed) {
        this.distance = distance;
        this.fuelUsed = fuelUsed;
    }

    // Abstract method to calculate fuel consumption
    public abstract double calculateFuelConsumption();
}
