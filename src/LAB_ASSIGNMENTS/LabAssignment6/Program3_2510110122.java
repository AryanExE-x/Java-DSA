package LAB_ASSIGNMENTS.LabAssignment6;
class Person{
    String name;
    String email;

    Person(String name,String email){
        this.name=name;
        this.email=email;
        System.out.println("Constructor Execution Order: 1 Person");
    }

    void displayDetails(){
        System.out.println("Name: "+name);
        System.out.println("Email: "+email);
    }
}

class employee extends Person{
    int employeeId;
    double salary;

    employee(String name,String email,int employeeId,double salary){
        super(name,email);
        this.employeeId=employeeId;
        this.salary=salary;
        System.out.println("Constructor Execution Order: 2 Employee");      

    }

    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Employee ID: "+employeeId);
        System.out.println("Salary: "+salary);
    }
}

class Faculty extends employee{
    String department;
    String researchArea;

    Faculty(String name,String email,int employeeId,double salary,String department,String researchArea){
        super(name,email,employeeId,salary);
        this.department=department;
        this.researchArea=researchArea;
        System.out.println("Constructor Execution Order: 3 Faculty");
    }

    @Override
    void displayDetails(){
        super.displayDetails();
        System.out.println("Department: "+department);
        System.out.println("Research Area: "+researchArea);
    }
}
public class Program3_2510110122 {
    public static void main(String[] args){
        employee emp1 = new employee("Ekansh","ej577@snu.edu.in",136,5000);
        System.out.println();
        emp1.displayDetails();
        
        System.out.println("-------------------");

        Faculty faculty=new Faculty("Aryan","ap818@snu.edu.in",101,1000,"Computer Science","AI/ML");
        System.out.println();
        faculty.displayDetails();
    }

}
