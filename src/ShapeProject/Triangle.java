package ShapeProject;

class Triangle extends Shape {
    // Subclass representing a triangle
    private double base;
    private double height;

    // Constructor
    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    // Implement the abstract method
    @Override
    public double calculateArea() {
        return (base * height) / 2;
    }
}

