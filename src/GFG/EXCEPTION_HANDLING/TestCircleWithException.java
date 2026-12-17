package GFG.EXCEPTION_HANDLING;

class CircleWithException {

    private double radius; // The radius of the circle

    private static int numberOfObjects = 0; 
    // The number of objects created

    public CircleWithException() {
        // Construct a circle with radius 1
        this(1.0);
    }

    public CircleWithException(double newRadius) {
        // Construct a circle with a specified radius
        setRadius(newRadius);
        numberOfObjects++;
    }

    public double getRadius() {
        // Return radius
        return radius;
    }

    public void setRadius(double newRadius) throws IllegalArgumentException {

        if (newRadius >= 0)
            radius = newRadius;
        else
            throw new IllegalArgumentException("Radius cannot be negative");
    }

    public static int getNumberOfObjects() {
        // Return numberOfObjects
        return numberOfObjects;
    }

    public double findArea() {
        // Return the area of this circle
        return radius * radius * 3.14159;
    }
}
public class TestCircleWithException {

    public static void main(String[] args) {

        try {
            CircleWithException c1 =
                    new CircleWithException(5);

            CircleWithException c2 =
                    new CircleWithException(0);

            CircleWithException c3 =
                    new CircleWithException(-5);
        }

        catch (IllegalArgumentException ex) {
            System.out.println(ex);
            throw new IllegalArgumentException("hmm");
        }

        System.out.println("Number of objects created: " +
                CircleWithException.getNumberOfObjects());
    }
}