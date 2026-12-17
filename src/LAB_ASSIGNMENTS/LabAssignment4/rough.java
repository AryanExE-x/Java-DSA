package LAB_ASSIGNMENTS.LabAssignment4;

public class rough {

    static class Circle2D {
        private double x;
        private double y;
        private double radius;

        Circle2D() {
            this.x = 0;
            this.y = 0;
            this.radius = 1;
        }

        Circle2D(double x, double y, double radius) {
            this.x = x;
            this.y = y;
            this.radius = radius;
        }
        double getX() {
            return x;
        }
        double getY() {
            return y;
        }

        double getRadius() {
            return radius;
        }

        double getArea() {
            return Math.PI * radius * radius;
        }

        double getPerimeter() {
            return 2 * Math.PI * radius;
        }
        boolean contains(double x, double y) {

            double distance = Math.sqrt(
                    Math.pow(this.x - x, 2) +
                            Math.pow(this.y - y, 2)
            );
            return distance <= radius;
        }
        boolean contains(Circle2D circle) {
            double distance = Math.sqrt(
                    Math.pow(this.x - circle.x, 2) +
                            Math.pow(this.y - circle.y, 2)
            );

            return distance + circle.radius <= this.radius;
        }

        boolean overlaps(Circle2D circle) {

            double distance = Math.sqrt(
                    Math.pow(this.x - circle.x, 2) +
                            Math.pow(this.y - circle.y, 2)
            );

            return distance <= this.radius + circle.radius;
        }
    }


    public static void main(String[] args) {
        Circle2D c1 = new Circle2D(2, 2, 5.5);
        System.out.println("Area of Circle: " + c1.getArea());
        System.out.println("Perimeter of Circle: " + c1.getPerimeter());
        System.out.println(
                "Does c1 contain point (3,3)? "
                        + c1.contains(3, 3)
        );
        System.out.println(
                "Does c1 contain Circle(4,5,10.5)? "
                        + c1.contains(new Circle2D(4, 5, 10.5))
        );
        System.out.println(
                "Does c1 overlap Circle(3,5,2.3)? "
                        + c1.overlaps(new Circle2D(3, 5, 2.3))
        );
    }
}