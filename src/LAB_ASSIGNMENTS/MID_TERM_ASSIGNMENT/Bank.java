package LAB_ASSIGNMENTS.MID_TERM_ASSIGNMENT;

public class Bank {
    private Account[] accounts;
    private int accountCount;

    public Bank(int size) {
        accounts = new Account[size];
        accountCount = 0;
    }

    public Account findAccount(int accountNumber) {
        for(int i = 0; i < accountCount; i++) {
            if(accounts[i].getAccountNumber() == accountNumber) {
                return accounts[i];
            }
        }
        return null;
    }

    public void addAccount(Account account) {
        if(accountCount == accounts.length) {
            System.out.println("Account limit reached.");
            return;
        }

        if(findAccount(account.getAccountNumber()) != null) {
            System.out.println("Account number already exists.");
            return;
        }

        accounts[accountCount] = account;
        accountCount++;
        System.out.println("Account created successfully.");
    }

    public void deposit(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);

        if(account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.deposit(amount);
    }

    public void withdraw(int accountNumber, double amount) {
        Account account = findAccount(accountNumber);

        if(account == null) {
            System.out.println("Account not found.");
            return;
        }

        // Polymorphism: the overridden withdraw() of the actual account type is called.
        account.withdraw(amount);
    }

    public void displayAccount(int accountNumber) {
        Account account = findAccount(accountNumber);

        if(account == null) {
            System.out.println("Account not found.");
            return;
        }

        account.displayAccountDetails();
    }

    public void displayAllAccounts() {
        if(accountCount == 0) {
            System.out.println("No accounts available.");
            return;
        }

        for(int i = 0; i < accountCount; i++) {
            System.out.println("-------------------------");
            accounts[i].displayAccountDetails();
        }
    }

    public int getAccountCount() {
        return accountCount;
    }
}