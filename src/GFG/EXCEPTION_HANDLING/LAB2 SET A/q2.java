package GFG.EXCEPTION_HANDLING.LAB2 SET A;


import java.util.Scanner;

// Custom Exception
class InvalidMarksException extends Exception {

    InvalidMarksException(String message) {
        super(message);
    }
}

// Base class
abstract class Student {

    String name;
    double m1, m2, m3;

    Student(String name, double m1, double m2, double m3)
            throws InvalidMarksException {

        // Validate marks
        if (m1 < 0 || m1 > 100 ||
            m2 < 0 || m2 > 100 ||
            m3 < 0 || m3 > 100) {

            throw new InvalidMarksException("Marks must be between 0 and 100!");
        }

        this.name = name;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    // Abstract method
    abstract double calculateResult();
}

// Derived class 1
class EngineeringStudent extends Student {

    EngineeringStudent(String name, double m1, double m2, double m3)
            throws InvalidMarksException {

        super(name, m1, m2, m3);
    }

    @Override
    double calculateResult() {

        return (m1 + m2 + m3) / 3;
    }
}

// Derived class 2
class ManagementStudent extends Student {

    ManagementStudent(String name, double m1, double m2, double m3)
            throws InvalidMarksException {

        super(name, m1, m2, m3);
    }

    @Override
    double calculateResult() {

        return ((m1 + m2 + m3) / 3) + 5;
    }
}

// Main class
public class q2 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        try {

            String category = sc.next();
            String name = sc.next();

            double m1 = sc.nextDouble();
            double m2 = sc.nextDouble();
            double m3 = sc.nextDouble();

            // Parent class reference
            Student s=null;

            if (category.equalsIgnoreCase("Engineering")) {

                s = new EngineeringStudent(name, m1, m2, m3);

            } 
            else if (category.equalsIgnoreCase("Management")) {

                s = new ManagementStudent(name, m1, m2, m3);

            } 
            else {

                System.out.println("Invalid category!");
                return;
            }

            // Display result
            System.out.println("Student: " + s.name);
            System.out.println("Category: " + category);
            System.out.println("Average: " + s.calculateResult());

        } catch (InvalidMarksException e) {

            System.out.println("Exception: " + e.getMessage());

        }

        sc.close();
    }
}
