package LAB_ASSIGNMENTS.LabAssignment9;

class BankAccount {

    private int balance;

    BankAccount(int balance) {
        this.balance = balance;
    }

    // WITHOUT SYNCHRONIZATION
    void withdraw(int amount) {

        System.out.println(Thread.currentThread().getName() + " is trying to withdraw " + amount);

        if (balance >= amount) {

            System.out.println(Thread.currentThread().getName() + " found sufficient balance.");

            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            balance = balance - amount;

            System.out.println(Thread.currentThread().getName() + " successfully withdrew " + amount);

        }
        else {
            System.out.println(Thread.currentThread().getName() + " : Insufficient balance!");
        }
    }

    // WITH SYNCHRONIZATION
    synchronized void withdrawSynchronized(int amount) {

        System.out.println(Thread.currentThread().getName() + " is trying to withdraw " + amount);

        if (balance >= amount) {

            System.out.println(Thread.currentThread().getName() + " found sufficient balance.");

            try {
                Thread.sleep(100);
            }
            catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }

            balance = balance - amount;

            System.out.println(Thread.currentThread().getName() + " successfully withdrew " + amount);

        }
        else {
            System.out.println(Thread.currentThread().getName() + " : Insufficient balance!");
        }
    }

    int getBalance() {
        return balance;
    }
}

// Customer thread
class Customer implements Runnable {

    BankAccount account;
    int amount;
    boolean synchronizedWithdrawal;

    Customer(BankAccount account, int amount,boolean synchronizedWithdrawal) {
        this.account = account;
        this.amount = amount;
        this.synchronizedWithdrawal = synchronizedWithdrawal;
    }

    public void run() {

        if (synchronizedWithdrawal) {
            account.withdrawSynchronized(amount);
        }
        else {
            account.withdraw(amount);
        }
    }
}

public class Program5 {

    public static void main(String[] args) {

        // =================================
        // WITHOUT SYNCHRONIZATION
        // =================================

        System.out.println("WITHOUT SYNCHRONIZATION");

        BankAccount account1 = new BankAccount(1000);

        Thread t1 = new Thread(new Customer(account1, 700, false), "Customer 1");

        Thread t2 = new Thread(new Customer(account1, 700, false), "Customer 2");

        Thread t3 = new Thread(new Customer(account1, 700, false), "Customer 3");

        t1.start();
        t2.start();
        t3.start();

        try {
            t1.join();
            t2.join();
            t3.join();
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Final Balance: " + account1.getBalance());


        // =================================
        // WITH SYNCHRONIZATION
        // =================================

        System.out.println("\nWITH SYNCHRONIZATION");

        BankAccount account2 = new BankAccount(1000);

        Thread t4 = new Thread(new Customer(account2, 700, true), "Customer 1");

        Thread t5 = new Thread(new Customer(account2, 700, true), "Customer 2");

        Thread t6 = new Thread(new Customer(account2, 700, true), "Customer 3");

        t4.start();
        t5.start();
        t6.start();

        try {
            t4.join();
            t5.join();
            t6.join();
        }
        catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        System.out.println("Final Balance: " + account2.getBalance());
    }
}