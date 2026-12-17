package LAB_ASSIGNMENTS.LabAssignment9;
import java.util.Scanner;

class StudentResult implements Runnable {

    String name;
    int marks;

    // Constructor
    StudentResult(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    public void run() {

        try {
            // Wait for 2 seconds
            Thread.sleep(2000);

            // Calculate result
            String result;

            if (marks >= 40) {
                result = "PASS";
            } 
            else {
                result = "FAIL";
            }

            // Print complete result together
            synchronized (System.out) {

                System.out.println("\nStudent Name: " + name);
                System.out.println("Marks: " + marks);
                System.out.println("Result: " + result);
                System.out.println("----------------------");

            }

        }
        catch (InterruptedException e) {
            System.out.println("Thread interrupted");
        }
    }
}

public class Programm3 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentResult[] students = new StudentResult[3];

        // Taking input
        for (int i = 0; i < 3; i++) {

            System.out.println("\nEnter details of Student " + (i + 1));

            System.out.print("Enter student name: ");
            String name = sc.nextLine();

            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            sc.nextLine();

            students[i] = new StudentResult(name, marks);
        }

        // Creating three threads
        Thread t1 = new Thread(students[0], "Thread 1");
        Thread t2 = new Thread(students[1], "Thread 2");
        Thread t3 = new Thread(students[2], "Thread 3");

        System.out.println("\nProcessing Results...");

        // Starting threads
        t1.start();
        t2.start();
        t3.start();

        sc.close();
    }
}