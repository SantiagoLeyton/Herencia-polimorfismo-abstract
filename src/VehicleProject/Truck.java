package VehicleProject;

class Truck extends Vehicle {
    // Subclass representing a truck
    // Constructor
    public Truck(double distance, double fuelUsed) {
        super(distance, fuelUsed);
    }

    // Implement the abstract method
    @Override
    public double calculateFuelConsumption() {
        // Trucks are less efficient, but we still calculate km/l
        return distance / fuelUsed;
    }
}