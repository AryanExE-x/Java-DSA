package GFG.EXCEPTION_HANDLING.LAB2 SET B;
import java.util.ArrayList;
import java.util.Scanner;
import java.text.DecimalFormat;

// Abstract class
abstract class Shape {

    abstract double area();

    abstract double perimeter();
}

// Interface
interface Printable {
    void printDetails();
}

// Circle class
class Circle extends Shape implements Printable {

    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void printDetails() {
       

        System.out.println("Circle:");
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

// Rectangle class
class Rectangle extends Shape implements Printable {

    double length, breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    @Override
    double area() {
        return length * breadth;
    }

    @Override
    double perimeter() {
        return 2 * (length + breadth);
    }

    @Override
    public void printDetails() {
       

        System.out.println("Rectangle:");
        System.out.println("Area: " + area());
        System.out.println("Perimeter: " + perimeter());
    }
}

// Main class
public class LabQuestion2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);  
        
        
        
        System.out.println("Enter dimension for circle: ");
        int radius = sc.nextInt();
        Circle c = new Circle(radius);
        System.out.println("Enter length and breadth for rectangle: ");
        int length = sc.nextInt();
        int breadth = sc.nextInt();
        Rectangle r = new Rectangle(length, breadth);
        Shape[] shapes = new Shape[2];
        shapes[0]=c;
        shapes[1]=r;
        // ((Printable) shapes[i]).printDetails(); using for loop till i=0->shapes.length
        for(Shape s : shapes){
            Printable p = (Printable)s;
            p.printDetails();
        }

        
        
        
    }
}