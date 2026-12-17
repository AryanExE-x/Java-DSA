package LAB_ASSIGNMENTS.LabAssignment7;


import java.util.Scanner;

// Custom exception for division by zero
class DivisionByZeroException extends Exception {
    DivisionByZeroException(String msg) {
        super(msg);
    }
}

// Custom exception for negative square root
class NegativeSquareRootException extends Exception {
    NegativeSquareRootException(String msg) {
        super(msg);
    }
}

// Custom exception for negative factorial
class NegativeFactorialException extends Exception {
    NegativeFactorialException(String msg) {
        super(msg);
    }
}
public class Program3 {
    static double divide(double a, double b)
            throws DivisionByZeroException {
        if (b == 0) {
            throw new DivisionByZeroException(
                "Division by zero is not allowed."
            );
        }
        return a / b;
    }
    static double squareRoot(double n)
            throws NegativeSquareRootException {
        if (n < 0) {
            throw new NegativeSquareRootException(
                "Square root of a negative number is not allowed."
            );
        }
        return Math.sqrt(n);
    }
    static long factorial(int n)
            throws NegativeFactorialException {
        if (n < 0) {
            throw new NegativeFactorialException(
                "Factorial of a negative number is not allowed."
            );
        }
        long fact = 1;
        for (int i = 1; i <= n; i++) {
            fact *= i;
        }
        return fact;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n--- Arithmetic Menu ---");
            System.out.println("1. Division");
            System.out.println("2. Square Root");
            System.out.println("3. Factorial");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            try {
                switch (choice) {
                    case 1:
                        System.out.print("Enter two numbers: ");
                        double a = sc.nextDouble();
                        double b = sc.nextDouble();
                        System.out.println("Result = " + divide(a, b));
                        break;
                    case 2:
                        System.out.print("Enter a number: ");
                        double num = sc.nextDouble();
                        System.out.println(
                            "Square root = " + squareRoot(num)
                        );
                        break;
                    case 3:
                        System.out.print("Enter an integer: ");
                        int n = sc.nextInt();
                        System.out.println(
                            "Factorial = " + factorial(n)
                        );
                        break;
                    case 4:
                        System.out.println("Exiting program...");
                        break;
                    default:
                        System.out.println("Invalid menu choice!");
                }
            } catch (DivisionByZeroException | NegativeSquareRootException | NegativeFactorialException e) {
                System.out.println("Error: " + e.getMessage());
            }
        } while (choice != 4);
        sc.close();
    }
}
