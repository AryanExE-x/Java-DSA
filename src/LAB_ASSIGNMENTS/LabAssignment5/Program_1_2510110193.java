package LAB_ASSIGNMENTS.LabAssignment5;

class Triangle {
    private double side1=1;
    private double side2=1;
    private double side3=1;
    public Triangle(){
    }
    public Triangle(double side1, double side2, double side3) {
        this.side1=side1;
        this.side2=side2;
        this.side3=side3;
    }
    public double getSide1() {
        return side1;
    }
    public void setSide1(double side1) {
        this.side1=side1;
    }
    public double getSide2() {
        return side2;
    }
    public void setSide2(double side2) {
        this.side2 = side2;
    }
    public double getSide3() {
        return side3;
    }
    public void setSide3(double side3) {
        this.side3 = side3;
    }
    public double getArea() {
        double s = getPerimeter() / 2; //SEMIPERIMETER
        return Math.sqrt(s * (s - side1) * (s - side2) * (s - side3));
    }
    public double getPerimeter() {
        return side1 + side2 + side3;
    }
}

public class Program_1_2510110193 {
    public static void main(String[] args) {
        Triangle t1 = new Triangle();
        t1.setSide1(4);
        t1.setSide2(5);
        t1.setSide3(6);

        Triangle t2 = new Triangle(1.5, 2.5, 3.5);

        System.out.println("Triangle 1:");
        System.out.println("Side 1: " + t1.getSide1());
        System.out.println("Side 2: " + t1.getSide2());
        System.out.println("Side 3: " + t1.getSide3());
        System.out.println("Perimeter: " + t1.getPerimeter());
        System.out.println("Area: " + t1.getArea());

        System.out.println();

        System.out.println("Triangle 2:");
        System.out.println("Side 1: " + t2.getSide1());
        System.out.println("Side 2: " + t2.getSide2());
        System.out.println("Side 3: " + t2.getSide3());
        System.out.println("Perimeter: " + t2.getPerimeter());
        System.out.println("Area: " + t2.getArea());
    }
}