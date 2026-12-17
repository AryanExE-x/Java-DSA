package LAB_ASSIGNMENTS.MID_TERM_ASSIGNMENT;

public class CurrentAccount extends Account {
    private double overdraftLimit;

    public CurrentAccount(int accountNumber, String customerName, double balance, double overdraftLimit) {
        super(accountNumber, customerName, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    // Overriding withdraw() to allow withdrawal up to the overdraft limit.
    @Override
    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        }
        else if(amount > getBalance() + overdraftLimit) {
            System.out.println("Withdrawal rejected: Overdraft limit exceeded.");
        }
        else {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful. Current balance: " + getBalance());
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("Account Type: Current Account");
        super.displayAccountDetails();
        System.out.println("Overdraft Limit: " + overdraftLimit);
    }
}