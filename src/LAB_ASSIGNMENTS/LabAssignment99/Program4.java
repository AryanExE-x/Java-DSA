package LAB_ASSIGNMENTS.LabAssignment99;

import java.util.Random;

class SharedData {

    int number;
    boolean available = false;

    synchronized void produce(int n) {

        number = n;
        available = true;

        System.out.println("Producer generated: " + number);

        notifyAll();
    }

    synchronized int consume() {

        while (!available) {
            try {
                wait();
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return -1;
            }
        }

        available = false;
        return number;
    }
}

class Producer implements Runnable {

    SharedData data;

    Producer(SharedData data) {
        this.data = data;
    }

    public void run() {

        Random random = new Random();

        int n = random.nextInt(9999) + 1;

        data.produce(n);
    }
}

class Consumer implements Runnable {

    SharedData data;

    Consumer(SharedData data) {
        this.data = data;
    }

    String numberToWords(int n) {

        String[] ones = {
            "", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
        };

        String[] tens = {
            "", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };

        if (n == 0)
            return "Zero";

        if (n < 20)
            return ones[n];

        if (n < 100)
            return tens[n / 10] +
                (n % 10 != 0 ? " " + ones[n % 10] : "");

        if (n < 1000)
            return ones[n / 100] + " Hundred" +
                (n % 100 != 0 ? " " + numberToWords(n % 100) : "");

        return ones[n / 1000] + " Thousand" +
            (n % 1000 != 0 ? " " + numberToWords(n % 1000) : "");
    }

    public void run() {

        int n = data.consume();

        if (n != -1) {
            System.out.println("Consumer received: " + n);

            System.out.println("Number in words: "
                    + numberToWords(n));
        }
    }
}

public class Program4 {

    public static void main(String[] args) {

        SharedData data = new SharedData();

        Producer p = new Producer(data);
        Consumer c = new Consumer(data);

        Thread t1 = new Thread(p, "Producer Thread");
        Thread t2 = new Thread(c, "Consumer Thread");

        t2.start();
        t1.start();
    }
}
