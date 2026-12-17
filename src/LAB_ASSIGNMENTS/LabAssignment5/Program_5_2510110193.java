package LAB_ASSIGNMENTS.LabAssignment5;

class MyCircle {

    private double radius = 1.0;
    private String color = "red";
    public MyCircle() {
    }
    public MyCircle(double radius) {
        this.radius = radius;
    }
    public MyCircle(double radius, String color) {
        this.radius = radius;
        this.color = color;
    }
    public double getRadius() {
        return radius;
    }
    public void setRadius(double radius) {
        this.radius = radius;
    }
    public String getColor() {
        return color;
    }
    public void setColor(String color) {
        this.color = color;
    }
    public double getArea() { 
        return Math.PI * radius * radius;
    }
    @Override
    public String toString() {
        return "Circle[radius=" + radius + ", color=" + color + "]";
    }
}

class Cylinder extends MyCircle {
    private double height = 1.0;
    public Cylinder() {
    }
    public Cylinder(double radius) {
        super(radius);
    }
    public Cylinder(double radius, double height) {
        super(radius);
        this.height = height;
    }
    public Cylinder(double radius, double height, String color) {
        super(radius, color);
        this.height = height;
    }
    public double getHeight() {
        return height;
    }
    public void setHeight(double height) {
        this.height = height;
    }
    public double getVolume() {
        return getArea() * height;
    }
    @Override
    public String toString() {
        return "Cylinder[radius=" + getRadius()
                + ", height=" + height
                + ", color=" + getColor() + "]";
    }
}

public class Program_5_2510110193 {
    public static void main(String[] args) {
        MyCircle circle1=  new MyCircle(2);
        MyCircle circle2=  new MyCircle(2,"black");
        Cylinder c1 = new Cylinder();
        Cylinder c2 = new Cylinder(5);
        Cylinder c3 = new Cylinder(5, 10);
        Cylinder c4 = new Cylinder(5, 10, "blue");
        System.out.println(c1);
        System.out.println("Volume = " + c1.getVolume());
        System.out.println();
        System.out.println(c2);
        System.out.println("Volume = " + c2.getVolume());
        System.out.println();
        System.out.println(c3);
        System.out.println("Volume = " + c3.getVolume());
        System.out.println();
        System.out.println(c4);
        System.out.println("Volume = " + c4.getVolume());
    }
}