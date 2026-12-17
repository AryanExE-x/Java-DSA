package LAB_ASSIGNMENTS.LabAssignment8;


import java.util.ArrayList;


abstract class Employee {

    private int employeeId;
    private String name;
    private double basicSalary;

    // Parameterized constructor
    Employee(int employeeId, String name, double basicSalary) {

        if (basicSalary < 0) {
            throw new IllegalArgumentException("Basic salary cannot be negative!");
        }

        this.employeeId = employeeId;
        this.name = name;
        this.basicSalary = basicSalary;
    }

    // Getters
    public int getEmployeeId() {
        return employeeId;
    }

    public String getName() {
        return name;
    }

    public double getBasicSalary() {
        return basicSalary;
    }

    // Abstract method
    abstract double calculateSalary();

    // Concrete method
    public void displayDetails() {

        System.out.println("Employee ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
        System.out.println("Total Salary: " + calculateSalary());
    }
}


class Professor extends Employee {

    private double researchAllowance;

    Professor(int employeeId, String name,
              double basicSalary, double researchAllowance) {

        super(employeeId, name, basicSalary);

        if (researchAllowance < 0) {
            throw new IllegalArgumentException("Research allowance cannot be negative!");
        }

        this.researchAllowance = researchAllowance;
    }

    @Override
    double calculateSalary() {
        return getBasicSalary() + researchAllowance;
    }
}


class AdministrativeStaff extends Employee {

    private double overtimePay;

    AdministrativeStaff(int employeeId, String name,
                        double basicSalary, double overtimePay) {

        super(employeeId, name, basicSalary);

        if (overtimePay < 0) {
            throw new IllegalArgumentException("Overtime pay cannot be negative!");
        }

        this.overtimePay = overtimePay;
    }

    @Override
    double calculateSalary() {
        return getBasicSalary() + overtimePay;
    }
}


public class Program2 {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        try {

            // Creating Professor objects
            employees.add(
                new Professor(101, "Archit Somani", 80000, 15000)
            );

            employees.add(
                new Professor(102, "Sumit Shekhar", 75000, 12000)
            );

            // Creating Administrative Staff objects
            employees.add(
                new AdministrativeStaff(201, "Rajeev Singh", 40000, 5000)
            );

            employees.add(
                new AdministrativeStaff(202, "Shailendra Shukla", 35000, 7000)
            );

        }
        catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Displaying employee details
        System.out.println("===== UNIVERSITY PAYROLL SYSTEM =====");

        for (Employee emp : employees) {

            System.out.println("\n----------------------------");

            emp.displayDetails();
        }
    }
}
