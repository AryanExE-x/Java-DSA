package LAB_ASSIGNMENTS.LabAssignment3;

import java.util.Scanner;

public class Program2_2510110122 {
    public static void main(String[] args) {
        System.out.println("CALCULATOR USING DO WHILE LOOP");
        Scanner input = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int a = input.nextInt();
        System.out.print("Enter second number: ");
        int b = input.nextInt();
        int ans = 0;
        char operator;
        do {
            System.out.print("Enter your operation (+, -, *, /): ");
            operator = input.next().charAt(0);
            if (operator == '+') {
                ans = a + b;
                System.out.println("Your answer is: " + ans);
            }
            else if (operator == '-') {
                ans = a - b;
                System.out.println("Your answer is: " + ans);
            }
            else if (operator == '*') {
                ans = a * b;
                System.out.println("Your answer is: " + ans);
            }
            else if (operator == '/') {
                ans = a / b;
                System.out.println("Your answer is: " + ans);
            }
            else {
                System.out.println("Invalid operator!");
                break;
            }
        } while (true);

    }
}