package LAB_ASSIGNMENTS.LabAssignment9;

class NumberThread extends Thread {

    // Constructor to assign a unique thread name
    NumberThread(String name) {
        super(name);
    }

    // Code executed by each thread
    public void run() {

        for (int i = 1; i <= 10; i++) {
            System.out.println(Thread.currentThread().getName() + " : " + i);
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted : " + e.getMessage());
            }
        }

    }
}
public class Program2 {

    public static void main(String[] args) {

        // Creating three thread objects
        NumberThread t1 = new NumberThread("Thread 1");
        NumberThread t2 = new NumberThread("Thread 2");
        NumberThread t3 = new NumberThread("Thread 3");

        // Starting all three threads
        t1.start();
        t2.start();
        t3.start();
    }
}