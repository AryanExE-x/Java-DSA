package LAB_ASSIGNMENTS.LabAssignment7;
import java.util.Scanner;

class StudentMarks {
    int[] marks;

    StudentMarks(int n) {
        marks = new int[n];
    }

    void setMarks(int index, int marks) {
        if (index < 0 || index >= this.marks.length) {
            throw new ArrayIndexOutOfBoundsException("Invalid student index.");
            
        }
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100.");
        }
        this.marks[index] = marks;
    }
    void displayMarks() {
        System.out.println("\nStudent Marks:");
        for (int i = 0; i < marks.length; i++) {
            System.out.println("Student " + (i + 1) + ": " + marks[i]);
        }
    }
}

public class Program1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        StudentMarks s = new StudentMarks(n);

        while (true) {
            System.out.print("\nEnter student index (1 to " + n + ", or 0 to exit): ");
            int index = sc.nextInt();
            if (index == 0) {
                break;
            }
            System.out.print("Enter marks: ");
            int marks = sc.nextInt();
            try {
                try{
                    s.setMarks(index - 1, marks);
                    System.out.println("Marks updated successfully!");
                } catch (IllegalArgumentException e) {
                    System.out.println("Error: " + e.getMessage());
                }
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Error: Invalid student index!");
                
            } 

        }

        s.displayMarks();
        sc.close();
    }
}
