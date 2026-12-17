package LAB_ASSIGNMENTS.LabAssignment3;
import java.util.Scanner;
public class test {
    public static class members {
        String name;
        long acc_no;
        String type;
        double balance;
        public members(String name, long acc_no, String type, double balance) {
            this.name = name;
            this.acc_no = acc_no;
            this.type = type;
            this.balance = balance;
        }
        public void deposit(double amount) {
            balance += amount;
        }
        public void withdraw(double amount) {
            if (balance < amount)
                System.out.println("Insufficient balance");
            else
                balance -= amount;
        }
        public void display() {
            System.out.println("Name: " + name);
            System.out.println("Account number: " + acc_no);
            System.out.println("Account type: " + type);
            System.out.println("Balance: " + balance);
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = sc.nextLine();

        System.out.print("Enter account number: ");
        long acc_no = sc.nextLong();
        sc.nextLine();

        System.out.print("Enter account type: ");
        String type = sc.nextLine();

        System.out.print("Enter initial balance: ");
        double balance = sc.nextDouble();
        members m1 = new members(name, acc_no, type, balance);
        m1.display();

        System.out.println("\nChoose an operation:");
        System.out.println("1. Deposit");
        System.out.println("2. Withdraw");
        System.out.println("3. Display");
        int choice = sc.nextInt();
        if(choice == 1){
            System.out.print("Enter amount to deposit: ");
            double amount = sc.nextDouble();
            m1.deposit(amount);
            m1.display();
        }
        else if (choice == 2) {
            System.out.print("Enter amount to withdraw: ");
            double amount = sc.nextDouble();
            m1.withdraw(amount);
            m1.display();
        }
        else if (choice == 3) m1.display();
        else System.out.println("Invalid choice");
    }
}

