package LAB_ASSIGNMENTS.LabAssignment6;
abstract class Shape{
    abstract double getArea();
    abstract void display();
    abstract String getDescription();
}

class Circle extends Shape{
    double radius;

    Circle(double radius){
        this.radius=radius;
    }

    @Override
    double getArea(){
        return Math.PI*radius*radius;
    }

    @Override
    void display(){
        System.out.println("Area: "+getArea());
    }

    @Override
    String getDescription(){
        return "Circle with radius "+radius;
    }
}

class Rectangle extends Shape{
    double length;
    double width;

    Rectangle(double length,double width){
        this.length=length;
        this.width=width;
    }

    @Override
    double getArea(){
        return length*width;
    }

    @Override
    void display(){
        System.out.println("Area: "+getArea());
    }

    @Override
    String getDescription(){
        return "Rectangle with length "+length+" and width "+width;
    }
}

class Triangle extends Shape{
    double base;
    double height;

    Triangle(double base,double height){
        this.base=base;
        this.height=height;
    }

    @Override
    double getArea(){
        return 0.5*base*height;
    }

    @Override
    void display(){
        System.out.println("Area: "+getArea());
    }

    @Override
    String getDescription(){
        return "Triangle with base "+base+" and height "+height;
    }
}
public class Program5_2510110122 {
    public static void main(String[] args){
        Shape[] shapes={new Circle(5),new Rectangle(10,5),new Triangle(8,6)};

        for(int i=0;i<shapes.length;i++){
            System.out.println(shapes[i].getDescription());
            shapes[i].display();
            System.out.println();
        }
    }
}
