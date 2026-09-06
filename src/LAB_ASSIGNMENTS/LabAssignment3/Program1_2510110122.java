package LAB_ASSIGNMENTS.LabAssignment3;

import java.util.Scanner;

public class Program1_2510110122 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int count=0;
        int temp=n;
        while(temp!=0){
            temp=temp/10;
            count++;
        }
        System.out.printf("The number of digits in %d are %d",n,count);
    }
}
