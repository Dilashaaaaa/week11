package week11;



public class Circle extends Shape implements Drawable {
    private double radius;
    
    
    public Circle(double radius) {
        this.radius = radius;
    }
    
    
    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
    
    
    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }
    
    @Override
    public void draw() {
        System.out.println("Drawing a Circle with radius " + radius);
    }
    
    public double getRadius() {
        return radius;
    }
    
    public void setRadius(double radius) {
        if (radius > 0) {
            this.radius = radius;
        } else {
            System.out.println("Error: Radius must be positive");
        }
    }
}