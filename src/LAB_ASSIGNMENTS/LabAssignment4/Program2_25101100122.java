package LAB_ASSIGNMENTS.LabAssignment4;

import java.util.*;
public class Program2_25101100122 {
    public static void sort(int[] arr , int n , boolean reverse) {
        for (int i = 0 ; i < n - 1 ; i++) {
            for (int j = 0 ; j < n - i - 1 ; j++) {
                if (!reverse && arr[j] > arr[j + 1]) {
                    int temp = arr[j] ;
                    arr[j] = arr[j + 1] ;
                    arr[j + 1] = temp ;
                }
                else if (reverse && arr[j] < arr[j + 1]) {
                    int temp = arr[j] ;
                    arr[j] = arr[j + 1] ;
                    arr[j + 1] = temp ;
                }
            }
        }
    }
    public static void sort(int[] arr, int n) {
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    public static void sort(String[] arr, int n) {
        for (int i = 0 ; i < n - 1 ; i++) {
            for (int j = 0 ; j < n - i - 1 ; j++) {
                if (arr[j].compareTo(arr[j + 1]) > 0) {
                    String temp = arr[j] ;
                    arr[j] = arr[j + 1] ;
                    arr[j + 1] = temp ;
                }
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1 for Integer Array");
        System.out.println("Enter 2 for String Array");
        int c = sc.nextInt();
        if(c == 1){
            System.out.print("Enter size of array: ") ;
            int n = sc.nextInt() ;
            int[] arr = new int[n] ;
            System.out.println("Enter integers:") ;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            System.out.println("Enter true for descending or false for ascending:") ;
            boolean reverse = sc.nextBoolean() ;
            sort(arr, n, reverse) ;
            System.out.println("Sorted Array:") ;
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i] + " ") ;
            }
        }
        else if (c == 2) {
            System.out.print("Enter size of array: ") ;
            int n = sc.nextInt() ;
            sc.nextLine() ;
            String[] arr = new String[n] ;
            System.out.println("Enter string:") ;
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextLine() ;
            }
            sort(arr, n);
            System.out.println("Sorted Array:") ;
            for (int i = 0; i < n; i++) {
                System.out.println(arr[i]) ;
            }
        }
        else
            System.out.println("Error") ;
    }
}