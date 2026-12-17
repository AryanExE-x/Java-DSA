package LAB_ASSIGNMENTS.LabAssignment4;

import java.util.*;
public class Program1_25101100122_ {
    public static int largestOdd(int[] arr, int n, int index) {
        if (index == n)
            return Integer.MIN_VALUE;
        int current = largestOdd(arr, n, index + 1);
        if (arr[index] % 2 != 0) {
            return Math.max(arr[index], current);
        }
        return current;
    }
    public static int smallestEven(int[] arr, int n, int index) {
        if (index == n)
            return Integer.MAX_VALUE;
        int current = smallestEven(arr, n, index + 1);
        if (arr[index] % 2 == 0) {
            return Math.min(arr[index], current);
        }
        return current;
    }
    public static boolean isPrime(int num) {
        if (num < 2) {
            return false;
        }
        for (int i = 2; i * i <= num; i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
    public static int largestPrimeFactor(int[] arr, int n, int index) {
        if (index == n) {
            return 0;
        }
        int largest = largestPrimeFactor(arr, n, index + 1);
        int num = Math.abs(arr[index]);
        for (int i = 2; i <= num; i++) {
            if (num % i == 0 && isPrime(i)) {
                largest = Math.max(largest, i);
            }
        }
        return largest;
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the array: ");
        int n = s.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements of the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        int even = smallestEven(arr, n, 0);
        System.out.println("Smallest Even Number in the Array is: " + even);
        int odd = largestOdd(arr, n, 0);
        System.out.println("Largest Odd Number in the Array is: " + odd);
        int prime = largestPrimeFactor(arr, n, 0);
        System.out.println("Largest Prime Factor is: " + prime);
    }
}