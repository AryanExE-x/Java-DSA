class StudentResult implements Runnable{
    String name;
    int marks;
    StudentResult(String name,int marks){
        this.name=name;
        this.marks=marks;
    }
    public void run(){
        try{
            Thread.sleep(2000);
            String result;
            if(marks<=40) result="Fail";
            else result="Pass";
            
            synchronized(System.out){
                System.out.println("\nStudent name: " + name);
                System.out.println("Student Marks: " + marks);
                System.out.println("Result: " + result);
                System.out.println("---------------");
            }
        } catch(InterruptedException e){
            System.out.println("Thread Interrupted: " + e.getMessage());
        }
    }
}

public class Mavenproject1{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        StudentResult[] students = new StudentResult[3];
        for(int i=0;i<3;i++){
            System.out.println("Enter details");
            System.out.print("Enter name: ");
            String name = input.nextLine();
            System.out.print("Enter marks: ");
            int marks=input.nextInt();
            input.nextLine();
            students[i] = new StudentResult(name,marks);
        }
        
        Thread t1 = new Thread(students[0],"Thread 1");
        Thread t2 = new Thread(students[1],"Thread 2");
        Thread t3 = new Thread(students[2],"Thread 3");
        
        System.out.println("\nProcessing Results...");
        
        t1.start();
        t2.start();
        t3.start();
        input.close();
                
    }
}