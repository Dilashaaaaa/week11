package week11;

public class ShapeDemo {
    public static void main(String[] args) {
        
    
        Shape rectangle1 = new Rectangle(5.0, 3.0);
        Shape circle1 = new Circle(4.0);
        Shape rectangle2 = new Rectangle(7.5, 2.5);
        Shape circle2 = new Circle(6.5);
        
    
        System.out.println("Shape 1:");
        ((Drawable) rectangle1).draw();
        rectangle1.displayShapeInfo();
        
        System.out.println("Shape 2:");
        ((Drawable) circle1).draw();
        circle1.displayShapeInfo();
        
        System.out.println("Shape 3:");
        ((Drawable) rectangle2).draw();
        rectangle2.displayShapeInfo();
        
        System.out.println("Shape 4:");
        ((Drawable) circle2).draw();
        circle2.displayShapeInfo();
        
        double totalArea = rectangle1.calculateArea() + circle1.calculateArea() + rectangle2.calculateArea() + circle2.calculateArea();
        
        System.out.println("Total area of all shapes: " + totalArea);
    }
}