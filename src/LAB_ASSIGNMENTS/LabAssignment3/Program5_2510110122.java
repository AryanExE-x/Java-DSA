package LAB_ASSIGNMENTS.LabAssignment3;

import java.util.Scanner;
import java.util.Arrays;

public class Program5_2510110122 {
    public static void main(String[] args){
        Scanner input  = new Scanner(System.in);
        int[] arr = new int[11];
        arr= new int[]{1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11};
        int n=arr.length;
        for(int i=0;i<n;i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        System.out.println("Reversed array");
        int i=0;
        int j=n-1;
        while (i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;
            j--;
        }
        for(int el : arr){
            System.out.print(el + " ");
        }
        System.out.println();

    }
}
