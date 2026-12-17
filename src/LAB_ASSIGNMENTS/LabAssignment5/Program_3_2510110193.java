package LAB_ASSIGNMENTS.LabAssignment5;
class Shapes{
    double area(){
        return 0;
    };
}
class Circle extends Shapes{
    private double radius;
    public void setRadius(double radius){
        this.radius=radius;
    }
    public double getRadius(){
        return radius;
    }
    @Override
    double area(){
        return Math.PI*radius*radius;
    }
}
class Rectangle extends Shapes{
    private double length;
    private double breadth;
    public void setLength(double length){
        this.length=length;
    }
    public double getLength(){
        return length;
    }
    public void setBreadth(double breadth){
        this.breadth=breadth;
    }
    public double getBreadth(){
        return breadth;
    }
    @Override
    double area(){
        return length*breadth;
    }
}
class MyTriangle extends Shapes{
    private double a;
    private double b;
    private double c;
    public void setA(double a){
        this.a=a;
    }
    public double getA(){
        return a;
    }
    public void setB(double b){
        this.b=b;
    }
    public double getB(){
        return b;
    }
    public void setC(double c){
        this.c=c;
    }
    public double getC(){
        return c;
    }
    @Override
    double area(){
        double s = (a+b+c)/2;
        return Math.sqrt(s*(s-a)*(s-b)*(s-c));
    }
}
public class Program_3_2510110193 {
    public static void main(String[] args){
        Circle c = new Circle();
        Rectangle r = new Rectangle();
        MyTriangle t = new MyTriangle();

        c.setRadius(5);

        r.setLength(2);
        r.setBreadth(5);

        t.setA(2);
        t.setB(3);
        t.setC(5);
        
       
        // Print areas
        System.out.println("Area of Circle = " + c.area());
        System.out.println("Area of Rectangle = " + r.area());
        System.out.println("Area of Triangle = " + t.area());
    }
}
