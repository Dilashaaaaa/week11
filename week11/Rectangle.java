package week11;

public class Rectangle extends Shape implements Drawable {
    private double length;
    private double width;
    
    
    public Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    
    @Override
    public double calculateArea() {
        return length * width;
    }
    
    
    @Override
    public double calculatePerimeter() {
        return 2 * (length + width);
    }
    
    
    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle with length " + length + " and width " + width);
    }
    
    
    public double getLength() {
        return length;
    }
    
    public double getWidth() {
        return width;
    }
    public void setLength(double length) {
        if (length > 0) {
            this.length = length;
        } else {
            System.out.println("Error: Length must be positive");
        }
    }
    
    public void setWidth(double width) {
        if (width > 0) {
            this.width = width;
        } else {
            System.out.println("Error: Width must be positive");
        }
    }
}