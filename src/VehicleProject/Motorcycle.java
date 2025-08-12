package VehicleProject;

class Motorcycle extends Vehicle {
    // Subclass representing a motorcycle
    // Constructor
    public Motorcycle(double distance, double fuelUsed) {
        super(distance, fuelUsed);
    }

    // Implement the abstract method
    @Override
    public double calculateFuelConsumption() {
        // Motorcycles are generally more efficient
        return distance / fuelUsed;
    }
}
