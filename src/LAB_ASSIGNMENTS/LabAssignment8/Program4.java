package LAB_ASSIGNMENTS.LabAssignment8;

import java.util.*;

interface Measurable{
    double calculateArea();
    double calculatePerimeter();
}

abstract class Shape{
    private String color;

    Shape(String color){
        if(color==null||color.trim().isEmpty()){
            throw new IllegalArgumentException("Color cannot be empty!");
        }
        this.color=color;
    }

    public String getColor(){
        return color;
    }

    abstract void displayShapeType();
}

class Circle extends Shape implements Measurable{
    private double radius;

    Circle(String color,double radius){
        super(color);

        if(radius<=0){
            throw new IllegalArgumentException("Radius must be positive!");
        }
        this.radius=radius;
    }

    @Override
    void displayShapeType(){
        System.out.println("Shape Type: Circle");
    }

    @Override
    public double calculateArea(){
        return Math.PI*radius*radius;
    }

    @Override
    public double calculatePerimeter(){
        return 2*Math.PI*radius;
    }
}

class Rectangle extends Shape implements Measurable{
    private double length;
    private double width;

    Rectangle(String color,double length,double width){
        super(color);

        if(length<=0||width<=0){
            throw new IllegalArgumentException("Length and width must be positive!");
        }

        this.length=length;
        this.width=width;
    }

    @Override
    void displayShapeType(){
        System.out.println("Shape Type: Rectangle");
    }

    @Override
    public double calculateArea(){
        return length*width;
    }

    @Override
    public double calculatePerimeter(){
        return 2*(length+width);
    }
}

class Triangle extends Shape implements Measurable{
    private double a,b,c;

    Triangle(String color,double a,double b,double c){
        super(color);

        if(a<=0||b<=0||c<=0){
            throw new IllegalArgumentException("All triangle sides must be positive!");
        }

        if(a+b<=c||a+c<=b||b+c<=a){
            throw new IllegalArgumentException("Invalid triangle! Triangle inequality violated.");
        }

        this.a=a;
        this.b=b;
        this.c=c;
    }

    @Override
    void displayShapeType(){
        System.out.println("Shape Type: Triangle");
    }

    @Override
    public double calculateArea(){
        double s=(a+b+c)/2;
        return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }

    @Override
    public double calculatePerimeter(){
        return a+b+c;
    }
}

public class Program4{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Shape> shapes=new ArrayList<>();

        System.out.print("Enter number of shapes: ");
        int n=sc.nextInt();
        sc.nextLine();

        for(int i=0;i<n;i++){
            System.out.println("\n===== Shape "+(i+1)+" =====");
            System.out.println("1. Circle");
            System.out.println("2. Rectangle");
            System.out.println("3. Triangle");
            System.out.print("Choose shape: ");
            int choice=sc.nextInt();
            sc.nextLine();

            try{
                System.out.print("Enter color: ");
                String color=sc.nextLine();

                Shape shape;

                if(choice==1){
                    System.out.print("Enter radius: ");
                    double radius=sc.nextDouble();

                    shape=new Circle(color,radius);
                }
                else if(choice==2){
                    System.out.print("Enter length: ");
                    double length=sc.nextDouble();

                    System.out.print("Enter width: ");
                    double width=sc.nextDouble();

                    shape=new Rectangle(color,length,width);
                }
                else if(choice==3){
                    System.out.print("Enter side a: ");
                    double a=sc.nextDouble();

                    System.out.print("Enter side b: ");
                    double b=sc.nextDouble();

                    System.out.print("Enter side c: ");
                    double c=sc.nextDouble();

                    shape=new Triangle(color,a,b,c);
                }
                else{
                    System.out.println("Invalid shape choice!");
                    continue;
                }

                shapes.add(shape);
                System.out.println("Shape added successfully!");
            }
            catch(IllegalArgumentException e){
                System.out.println("Error: "+e.getMessage());
            }
        }

        System.out.println("\n===== GEOMETRY APPLICATION =====");

        if(shapes.isEmpty()){
            System.out.println("No shapes available.");
        }

        for(Shape shape:shapes){
            System.out.println("\n---------------------------");

            shape.displayShapeType();
            System.out.println("Color: "+shape.getColor());

            Measurable m=(Measurable)shape;

            System.out.printf("Area: %.2f%n",m.calculateArea());
            System.out.printf("Perimeter: %.2f%n",m.calculatePerimeter());
        }

        sc.close();
    }
}