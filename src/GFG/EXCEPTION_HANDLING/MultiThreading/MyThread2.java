package GFG.EXCEPTION_HANDLING.MultiThreading;   //within the same class

public class MyThread2 extends Thread{
    public void run(){
        int i=1;
        while(true){
            System.out.println(i + "hellowww");
            i++;
        }
    }

    public static void main(String[] args) {
        MyThread2 t = new MyThread2();
        t.start();
        int i=1;
        while(true){
            System.out.println(i + "worldddd");
            i++;
        }
    }
    
}
