package GFG.EXCEPTION_HANDLING.MultiThreading;

public class ThreadTestRunnable implements Runnable{  //using runnable interface
    public void run(){
        int i=1;
        while (true) {
            System.out.println(i+ "  hello ");
            i++;
        }
    }

    public static void main(String[] args) {
        ThreadTestRunnable t = new ThreadTestRunnable();
        Thread th = new Thread(t);
        Thread th2 = new Thread(new ThreadTestRunnable(),"Name");  //assign the thread th2 name as "Name"
        th.start();
        int i=1;
        while (true) {
            System.out.println(i+ " world");
            i++;
        }
    }
}
