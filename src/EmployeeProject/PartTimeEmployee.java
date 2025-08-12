package EmployeeProject;

class PartTimeEmployee extends Employee {
    // Subclass representing a part-time employee
    private int workedHours; // Hours worked in the month

    // Constructor
    public PartTimeEmployee(String name, double hourlyRate, int workedHours) {
        super(name, hourlyRate);
        this.workedHours = workedHours;
    }

    // Implement the abstract method
    @Override
    public double calculateSalary() {
        return salary * workedHours;
    }
}
