package LAB_ASSIGNMENTS.LabAssignment4;

public class Program3_2510110122 {

    static class Student {
        String name;
        int rollNo;
        int marks1;
        int marks2;
        int marks3;
        Student(String name, int rollNo, int marks1, int marks2, int marks3) {
            this.name = name;
            this.rollNo = rollNo;
            this.marks1 = marks1;
            this.marks2 = marks2;
            this.marks3 = marks3;
        }
        void displayDetails() {
            System.out.println("Name of the Student: " + this.name);
            System.out.println("Roll no of the Student: " + this.rollNo);
            System.out.println("Marks of the Student: "
                    + this.marks1 + " "
                    + this.marks2 + " "
                    + this.marks3);
        }
        float calculateAverage() {
            float avg = (float) (marks1 + marks2 + marks3) / 3;
            return avg;
        }
    }
    public static void main(String[] args) {
        Student s1 = new Student("Aryan Prasad",122,97,95,91);
        s1.displayDetails();
        float average = s1.calculateAverage();
        System.out.println("The average of the marks is: " + average);
    }
}