package LAB_ASSIGNMENTS.LabAssignment7;

class Person {
    public java.util.Date dateCreated;
    public Person() {
        dateCreated = new java.util.Date();
        System.out.println(dateCreated);
        System.out.println("(1) Person's no-arg constructor is invoked");
    }
    
}

class Employee extends Person {

    public Employee() {
        this("(2) Invoke Employee's overloaded constructor");

        System.out.println("(3) Employee's no-arg constructor is invoked");
    }

    public Employee(String s) {
        System.out.println(s);
    }
}

class Faculty extends Employee {

    public Faculty() {
        System.out.println("(4) Faculty's no-arg constructor is invoked");
    }
}

public class Rough {
    public static void main(String[] args) {

        new Faculty();
        System.out.println();
        new Employee("aryan");

    }
}