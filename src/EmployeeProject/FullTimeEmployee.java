package EmployeeProject;

class FullTimeEmployee extends Employee {
    // Subclass representing a full-time employee
    private double bonus; // Additional bonus

    // Constructor
    public FullTimeEmployee(String name, double baseSalary, double bonus) {
        super(name, baseSalary);
        this.bonus = bonus;
    }

    // Implement the abstract method
    @Override
    public double calculateSalary() {
        return salary + bonus;
    }
}
