package LAB_ASSIGNMENTS.MID_TERM_ASSIGNMENT;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank(100);
        int choice;

        do {
            System.out.println("\n===== MINI BANKING MANAGEMENT SYSTEM =====");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Search Account");
            System.out.println("5. Display All Accounts");
            System.out.println("6. Display Account Count");
            System.out.println("7. Exit");
            System.out.print("Enter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            if(choice == 1) {
                System.out.print("Enter account type (1-Savings, 2-Current): ");
                int type = sc.nextInt();

                System.out.print("Enter account number: ");
                int accountNumber = sc.nextInt();
                sc.nextLine();

                if(accountNumber <= 0) {
                    System.out.println("Account number must be positive.");
                    continue;
                }

                if(bank.findAccount(accountNumber) != null) {
                    System.out.println("Account number already exists.");
                    continue;
                }

                System.out.print("Enter customer name: ");
                String name = sc.nextLine();

                if(name.length() == 0) {
                    System.out.println("Customer name cannot be empty.");
                    continue;
                }

                System.out.print("Enter initial deposit: ");
                double balance = sc.nextDouble();

                if(balance <= 0) {
                    System.out.println("Initial deposit must be positive.");
                    continue;
                }

                if(type == 1) {
                    System.out.print("Enter interest rate: ");
                    double interestRate = sc.nextDouble();

                    // SavingsAccount object is stored using an Account reference.
                    Account account = new SavingsAccount(accountNumber, name, balance, interestRate);
                    bank.addAccount(account);
                }
                else if(type == 2) {
                    System.out.print("Enter overdraft limit: ");
                    double overdraftLimit = sc.nextDouble();

                    // CurrentAccount object is stored using an Account reference.
                    Account account = new CurrentAccount(accountNumber, name, balance, overdraftLimit);
                    bank.addAccount(account);
                }
                else {
                    System.out.println("Invalid account type.");
                }
            }
            else if(choice == 2) {
                System.out.print("Enter account number: ");
                int accountNumber = sc.nextInt();

                System.out.print("Enter deposit amount: ");
                double amount = sc.nextDouble();

                bank.deposit(accountNumber, amount);
            }
            else if(choice == 3) {
                System.out.print("Enter account number: ");
                int accountNumber = sc.nextInt();

                System.out.print("Enter withdrawal amount: ");
                double amount = sc.nextDouble();

                bank.withdraw(accountNumber, amount);
            }
            else if(choice == 4) {
                System.out.print("Enter account number: ");
                int accountNumber = sc.nextInt();

                bank.displayAccount(accountNumber);
            }
            else if(choice == 5) {
                bank.displayAllAccounts();
            }
            else if(choice == 6) {
                System.out.println("Total accounts: " + bank.getAccountCount());
            }
            else if(choice == 7) {
                System.out.println("Exiting program.");
            }
            else {
                System.out.println("Invalid choice.");
            }

        } while(choice != 7);

        sc.close();
    }
}