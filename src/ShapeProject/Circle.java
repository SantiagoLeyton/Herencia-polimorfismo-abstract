package ShapeProject;

class Circle extends Shape {
    // Subclass representing a circle
    private double radius;

    // Constructor
    public Circle(double radius) {
        this.radius = radius;
    }

    // Implement the abstract method
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}

