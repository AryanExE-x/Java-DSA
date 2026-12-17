package LAB_ASSIGNMENTS.LabAssignment3;

import java.util.Scanner;

class BankAccount {
    String name;
    int accountNumber;
    String accountType;
    double balance;

    void assignInitialValues(String n, int accNo, String type, double bal) {
        name=n;
        accountNumber=accNo;
        accountType=type;
        balance=bal;
    }

    void deposit(double amount) {
        balance=balance+amount;
        System.out.println("Amount deposited successfully.");
        System.out.println("Current Balance: " + balance);
    }

    void withdraw(double amount) {
        if (amount<=balance) {
            balance=balance-amount;
            System.out.println("Amount withdrawn successfully.");
            System.out.println("Current Balance: " + balance);
        }
        else{
            System.out.println("Insufficient balance.");
            System.out.println();
        }
    }

    void display() {
        System.out.println("Account Holder Name: " + name);
        System.out.println("Account Balance: " + balance);
    }
}

public class Program4_2510110122 {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        BankAccount account=new BankAccount();
        int choice;
        do{
            System.out.println("\n--- BANK ACCOUNT ---");
            System.out.println("1. Assign Initial Values");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Display Account Holder Name and Respective Account Balance");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice=input.nextInt();
            switch(choice){
                case 1:
                    System.out.print("Enter depositor name: ");
                    input.nextLine();
                    String name=input.nextLine();
                    System.out.print("Enter account number: ");
                    int accountNumber=input.nextInt();
                    System.out.print("Enter type of account: ");
                    input.nextLine();
                    String accountType=input.nextLine();
                    System.out.print("Enter initial balance: ");
                    double balance=input.nextDouble();
                    account.assignInitialValues(
                            name,
                            accountNumber,
                            accountType,
                            balance
                    );
                    System.out.println("Initial values assigned successfully.");
                    break;
                case 2:
                    System.out.print("Enter amount to deposit: ");
                    double depositAmount=input.nextDouble();
                    account.deposit(depositAmount);
                    break;
                case 3:
                    System.out.print("Enter amount to withdraw: ");
                    double withdrawAmount=input.nextDouble();
                    account.withdraw(withdrawAmount);
                    break;
                case 4:
                    account.display();
                    break;
                case 5:
                    System.out.println("Exiting program...");
                    break;
                default:
                    System.out.println("Invalid choice!");
            }
        } while(choice!=5);
    }
}