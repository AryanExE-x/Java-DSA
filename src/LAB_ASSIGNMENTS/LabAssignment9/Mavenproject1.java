package LAB_ASSIGNMENTS.LabAssignment9;

class MyThread extends Thread{
    MyThread(String name){
        super(name);
    }
    
    public void run(){
        for(int i=1;i<=10;i++){
            System.out.println(Thread.currentThread().getName() + " : " + i);
            try{
                Thread.sleep(500);
            } catch(InterruptedException e){
                System.out.println("Thread Interrupted: " + e.getMessage());
            }
        }
    }
}

public class Mavenproject1{
    public static void main(String[] args) {
        MyThread t1 = new MyThread("Thread 1");
        MyThread t2 = new MyThread("Thread 2");
        MyThread t3 = new MyThread("Thread 3");
        t1.start();
        t2.start();
        t3.start();
    }
}