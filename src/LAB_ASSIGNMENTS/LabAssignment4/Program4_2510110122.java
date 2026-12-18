package LAB_ASSIGNMENTS.LabAssignment4;

import java.util.Scanner;
class Employee {
    int empId;
    String name;
    double salary;
    double x;
    Employee(int empId, String name, double salary) {
        this.empId = empId;
        this.name = name;
        this.salary = salary;
    }
    void displayDetails() {
        System.out.println("Employee ID: " + empId);
        System.out.println("Employee Name: " + name);
        System.out.println("Employee Salary: " + salary);
        System.out.println();
    }
}
public class Program4_2510110122 {

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.print("Enter number of employees: ");
        int n = s.nextInt();
        Employee[] employees = new Employee[n];
        for (int i = 0; i < n; i++) {
            System.out.println("\nEnter details of Employee " + (i + 1));
            System.out.print("Enter Employee ID: ");
            int empId = s.nextInt();
            s.nextLine();  // ⭐ consumes the leftover Enter
            System.out.print("Enter Employee Name: ");
            String name = s.nextLine();
            System.out.print("Enter Employee Salary: ");
            double salary = s.nextDouble();
            employees[i] = new Employee(empId, name, salary);
        }
        System.out.println("\n--- Employee Details ---");
        for (int i = 0; i < n; i++) {
            employees[i].displayDetails();
        }
        Employee highest = employees[0];
        for (int i = 1; i < n; i++) {
            if (employees[i].salary > highest.salary) {
                highest = employees[i];
            }
        }
        System.out.println("--- Employee with Highest Salary ---");
        highest.displayDetails();
    }
}