package LAB_ASSIGNMENTS.LabAssignment3;

import java.util.Scanner;

public class Program3_2510110122 {
    public static void fibonacci(int n) {
        int a=0;
        int b=1;
        for(int i=0;i<n;i++) {
            System.out.print(a + " ");
            int c=a+b;
            a=b;
            b=c;
        }
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any Number: ");
        int n=input.nextInt();
        fibonacci(n);
    }
}