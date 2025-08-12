package ShapeProject;

class Rectangle extends Shape {
    // Subclass representing a rectangle
    private double width;
    private double height;

    // Constructor
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    // Implement the abstract method
    @Override
    public double calculateArea() {
        return width * height;
    }
}
