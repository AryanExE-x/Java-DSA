package LAB_ASSIGNMENTS.LabAssignment8;
import java.util.ArrayList;
import java.util.Scanner;
abstract class Employee{
    private int employeeId;
    private String name;
    private double basicSalary;

    Employee(int employeeId,String name,double basicSalary){
        if(basicSalary<0){
            throw new IllegalArgumentException("Basic salary cannot be negative!");
        }
        this.employeeId=employeeId;
        this.name=name;
        this.basicSalary=basicSalary;
    }

    public int getEmployeeId(){
        return employeeId;
    }

    public String getName(){
        return name;
    }

    public double getBasicSalary(){
        return basicSalary;
    }

    abstract double calculateSalary();

    public void displayDetails(){
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Name: "+name);
        System.out.println("Basic Salary: "+basicSalary);
        System.out.println("Total Salary: "+ calculateSalary());
    }
}

class Professor extends Employee{
    private double researchAllowance;

    Professor(int employeeId,String name,double basicSalary,double researchAllowance){
        super(employeeId,name,basicSalary);

        if(researchAllowance<0){
            throw new IllegalArgumentException("Research allowance cannot be negative!");
        }
        this.researchAllowance=researchAllowance;
    }

    @Override
    double calculateSalary(){
        return getBasicSalary()+researchAllowance;
    }
}

class AdministrativeStaff extends Employee{
    private double overtimePay;
    
    AdministrativeStaff(int employeeId,String name,double basicSalary,double overtimePay){
        super(employeeId,name,basicSalary);

        if(overtimePay<0){
            throw new IllegalArgumentException("Overtime pay cannot be negative!");
        }
        this.overtimePay=overtimePay;
    }

    @Override
    double calculateSalary(){
        return getBasicSalary()+overtimePay;
    }
}

public class Program2_2{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        ArrayList<Employee> employees=new ArrayList<>();

        System.out.print("Enter number of employees: ");
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.println("\n===== Employee "+(i+1)+" =====");
            System.out.println("1. Professor");
            System.out.println("2. Administrative Staff");
            System.out.print("Enter employee type: ");
            int choice=sc.nextInt();

            try{
                System.out.print("Enter Employee ID: ");
                int id=sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Employee Name: ");
                String name=sc.nextLine();

                System.out.print("Enter Basic Salary: ");
                double salary=sc.nextDouble();

                Employee emp;

                if(choice==1){
                    System.out.print("Enter Research Allowance: ");
                    double allowance=sc.nextDouble();

                    emp=new Professor(id,name,salary,allowance);
                }
                else if(choice==2){
                    System.out.print("Enter Overtime Pay: ");
                    double overtime=sc.nextDouble();

                    emp=new AdministrativeStaff(id,name,salary,overtime);
                }
                else{
                    System.out.println("Invalid employee type!");
                    continue;
                }

                employees.add(emp);
                System.out.println("Employee added successfully!");
            }
            catch(IllegalArgumentException e){
                System.out.println("Error: "+e.getMessage());
            }
        }

        System.out.println("\n===== UNIVERSITY PAYROLL SYSTEM =====");

        if(employees.isEmpty()){
            System.out.println("No employees available.");
        }

        for(Employee emp:employees){
            System.out.println("\n----------------------------");
            emp.displayDetails();
        }

        sc.close();
    }
}