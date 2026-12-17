package LAB_ASSIGNMENTS.LabAssignment4;

import java.util.Scanner;

public class varArgs {
     static class VarargsDemo {

        public static int sum(int... numbers) {
            int total = 0;

            for (int n : numbers) {
                total += n;
            }

            return total;
        }
        public static void main(String[] args) {

            System.out.println(sum(10, 20));
            System.out.println(sum(10, 20, 30));
            System.out.println(sum(10, 20, 30, 40, 50));
            System.out.println();
        }
    }
}
