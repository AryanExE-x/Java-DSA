package LAB_ASSIGNMENTS.LabAssignment4;

import java.util.*;

public class trash {
    public static int smallestEven(int[] arr, int n, int index) {
        if (index == n - 1) {
            return arr[index];
        }
        int small = smallestEven(arr, n, index + 1);
        if (arr[index] % 2 == 0 && small % 2 != 0) {
            return arr[index];
        }
        else if (arr[index] % 2 == 0 && small % 2 == 0) {
            return Math.min(arr[index], small);
        }
        else {
            return small;
        }
    }
    public static int largestOdd(int[] arr, int n, int index) {
        if (index == n - 1) {
            return arr[index];
        }
        int large = largestOdd(arr, n, index + 1);
        if (arr[index] % 2 != 0 && large % 2 == 0) {
            return arr[index];
        }
        else if (arr[index] % 2 != 0 && large % 2 != 0) {
            return Math.max(arr[index], large);
        }
        else {
            return large;
        }
    }
    public static int largestPrimeFactor(int num, int divisor) {
        if (num == 1) {
            return 1;
        }
        if (divisor * divisor > num) {
            return num;
        }
        if (num % divisor == 0) {
            return Math.max(
                    divisor,
                    largestPrimeFactor(num / divisor, divisor)
            );
        }
        return largestPrimeFactor(num, divisor + 1);
    }
    public static int largestPrimeFactor(int[] arr, int n, int index) {
        if (index == n - 1) {
            return largestPrimeFactor(Math.abs(arr[index]), 2);
        }
        int current = largestPrimeFactor(Math.abs(arr[index]), 2);
        int remaining = largestPrimeFactor(arr, n, index + 1);
        return Math.max(current, remaining);
    }
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        int n = s.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = s.nextInt();
        }
        int even = smallestEven(arr, n, 0);
        System.out.println("Smallest Even Number in the Array is: " + even);
        System.out.println();
        int odd = largestOdd(arr, n, 0);
        System.out.println("Largest Odd Number in the Array is: " + odd);
        System.out.println();
        int prime = largestPrimeFactor(arr, n, 0);
        System.out.println("Largest Prime Factor in the Array is: " + prime);
    }
}