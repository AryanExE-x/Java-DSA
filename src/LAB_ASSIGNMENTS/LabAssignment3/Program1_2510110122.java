package LAB_ASSIGNMENTS.LabAssignment3;

import java.util.Scanner;

public class Program1_2510110122 {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        int count=0;
        int temp=n;
//        int rev=0;
        while(temp!=0){
//            int lastD=temp%10;
//            rev=rev*10 + lastD;
            temp=temp/10;
            count++;
        }
        if(n==0) System.out.printf("The number of digits in %d are 1",n);
        else{
            System.out.printf("The number of digits in %d are %d",n,count);
        }
//        System.out.println(rev);
    }
}
