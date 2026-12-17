package LAB_ASSIGNMENTS.LabAssignment5;
import java.util.Date;

class Person{
    String name;
    String address;
    long phoneNumber;
    String email;

    Person(String name,String address,long phoneNumber, String email){
        this.name=name;
        this.address=address;
        this.phoneNumber=phoneNumber;
        this.email=email;
    }
    @Override
    public String toString(){
        return "Class: Person, Name: " + name;
    }
}
class Student extends Person{
    static final String FRESHMAN="Freshman";
    static final String SOPHOMORE ="Sophomore";
    static final String JUNIOR ="Junior";
    static final String SENIOR ="Senior";

    String classStatus;
    Student(String name, String address, long phoneNumber, String email, String classStatus){
        super(name,address,phoneNumber,email);
        this.classStatus=classStatus;
    }
    @Override
    public String toString(){
        return "Class: Student, Name: " + name;
    }
}
class Employee extends Person{
    String office;
    double salary;
    Date dateHired;
    Employee(String name,String address,long phoneNumber,String email,String office,double salary,Date dateHired){
        super(name,address,phoneNumber,email);
        this.office=office;
        this.salary=salary;
        this.dateHired=dateHired;
    }
    @Override
    public String toString() {
        return "Class: " + getClass().getSimpleName() + " Name: "  + name;
    }
}
class Faculty extends Employee{
    String officeHours;
    String rank;
    Faculty(String name,String address,long phoneNumber,String email,String office,double salary,Date dateHired,String officeHours,String rank){
        super(name,address,phoneNumber,email,office,salary,dateHired);
        this.officeHours=officeHours;
        this.rank=rank;
    }
    @Override
    public String toString() {
        return "Class: " + getClass().getSimpleName() + " Name: "  + name;
    }
}
class Staff extends Employee{
    String title;
    Staff(String name, String address, long phoneNumber,
          String email, String office, double salary, Date dateHired,
          String title) {
        super(name, address, phoneNumber, email, office, salary, dateHired);
        this.title = title;
    }
    @Override
    public String toString() {
        return "Class: " + getClass().getSimpleName() + " Name: "  + name;
    }
}
public class Program_4_2510110193{
    public static void main(String[] args){
        Person p = new Person(
                "Aryan",
                "Delhi",
                9876543210L,
                "aryan@gmail.com"
        );

        Student s = new Student(
                "Rahul",
                "Noida",
                9876543211L,
                "rahul@gmail.com",
                Student.SOPHOMORE
        );

        Employee e = new Employee(
                "Aman",
                "Ghaziabad",
                9876543212L,
                "aman@gmail.com",
                "Office 101",
                50000,
                new Date()
        );

        Faculty f = new Faculty(
                "Dr. Sharma",
                "Delhi",
                9876543213L,
                "sharma@gmail.com",
                "Office 202",
                80000,
                new Date(),
                "10 AM - 12 PM",
                "Professor"
        );

        Staff st = new Staff(
                "Rohan",
                "Noida",
                9876543214L,
                "rohan@gmail.com",
                "Office 303",
                40000,
                new Date(),
                "Lab Assistant"
        );
        System.out.println(p);
        System.out.println(p.toString());
        System.out.println(s);
        System.out.println(e);
        System.out.println(f);
        System.out.println(st);
    }
}
