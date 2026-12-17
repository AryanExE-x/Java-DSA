package LAB_ASSIGNMENTS.LabAssignment6;
class Employee{
    String name;
    int employeeId;
    double basicSalary;

    Employee(String name,int employeeId,double basicSalary){
        this.name=name;
        this.employeeId=employeeId;
        this.basicSalary=basicSalary;
    }

    double calculateSalary(){
        return basicSalary;
    }

    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Salary: "+calculateSalary());
    }
}

class Manager extends Employee{
    Manager(String name,int employeeId,double basicSalary){
        super(name,employeeId,basicSalary);
    }

    @Override
    double calculateSalary(){
        return basicSalary+(basicSalary*0.20);
    }

    @Override
    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Salary: "+calculateSalary());
    }
}

class Developer extends Employee{
    Developer(String name,int employeeId,double basicSalary){
        super(name,employeeId,basicSalary);
    }

    @Override
    double calculateSalary(){
        return basicSalary+(basicSalary*0.15);
    }

    @Override
    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Salary: "+calculateSalary());
    }
}

public class Program1_2510110122 {
    public static void main(String[] args){
        Employee[] employees = new Employee[] {new Manager("Aryan", 101, 50000),new Developer("Rahul", 102, 40000)};
        int n = employees.length;
        for(int i=0;i<n;i++){
            employees[i].displayDetails();
            System.out.println();
        }
    }
}
