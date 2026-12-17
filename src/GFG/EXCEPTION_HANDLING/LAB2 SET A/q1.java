package GFG.EXCEPTION_HANDLING.LAB2 SET A;


import java.util.Scanner;

// Base class
class Employee {
    String name;
    double basicSalary;

    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }

    double calculateSalary() {
        return basicSalary;
    }
}

// Derived class 1
class PermanentEmployee extends Employee {

    PermanentEmployee(String name, double basicSalary) {
        super(name, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.20);
    }
}

// Derived class 2
class ContractEmployee extends Employee {

    ContractEmployee(String name, double basicSalary) {
        super(name, basicSalary);
    }

    @Override
    double calculateSalary() {
        return basicSalary + (basicSalary * 0.10);
    }
}

// Main class
public class q1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Number of employees: ");
        int n = sc.nextInt();

        Employee[] employees = new Employee[n];

        for (int i = 0; i < n; i++) {

            String name = sc.next();
            double salary = sc.nextDouble();

            if (i == 0) {
                employees[i] = new PermanentEmployee(name, salary);
            } 
            else {
                employees[i] = new ContractEmployee(name, salary);
            }
        }

        // Display employee details
        for (int i = 0; i < n; i++) {

            System.out.println("Employee: " + employees[i].name);

            System.out.println("Final Salary: "
                    + employees[i].calculateSalary());

            System.out.println();
        }

        sc.close();
    }
}
