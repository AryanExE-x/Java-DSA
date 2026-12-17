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
    public static int fibo(int n){
        if(n==0 || n==1) return n;
        else return fibo(n-1)+fibo(n-2);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter any Number: ");
        int n=input.nextInt();
        fibonacci(n);
        System.out.println();
        System.out.println(fibo(n));
    }
}