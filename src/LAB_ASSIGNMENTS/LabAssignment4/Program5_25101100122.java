package LAB_ASSIGNMENTS.LabAssignment4;
class circle {
    private double x ;
    private double y ;
    private double radius ;
    public circle(double x, double y, double radius) {
        this.x = x ;
        this.y = y ;
        this.radius = radius ;
    }
    public double getX() {
        return x ;
    }
    public double getY() {
        return y ;
    }
    public double getRadius() {
        return radius ;
    }
    public double getArea() {
        return Math.PI * radius * radius ;
    }
    public double getPerimeter() {
        return 2 * Math.PI * radius ;
    }
    public boolean contains(double px, double py) {
        double d = Math.sqrt((px - x) * (px - x) + (py - y) * (py - y)) ;
        return d < radius ; //true if it satisfies the condition of distance
    }
    public boolean contains(circle circle) {
        double dx=circle.x-x;
        double dy=circle.y-y;
        double d = Math.sqrt((dx) * (dx) + (dy) * (dy)) ;
        return (d + circle.radius) <= radius ;
    }
    public boolean overlaps(circle circle) {
        double d = Math.sqrt((circle.x - x) * (circle.x - x) + (circle.y - y) * (circle.y - y)) ;
        return d <= (radius + circle.radius) && d >= Math.abs(radius - circle.radius) ;
    }
}
public class Program5_25101100122 {

    public static void main(String[] args) {
        circle c1 = new circle(2, 2, 5.5) ;
        System.out.println("Area: " + c1.getArea()) ;
        System.out.println("Perimeter: " + c1.getPerimeter()) ;
        System.out.println(c1.contains(3, 3)) ;
        System.out.println(c1.contains(new circle(4, 5, 10.5))) ;
        System.out.println(c1.overlaps(new circle(3, 5, 2.3))) ;
    }
}