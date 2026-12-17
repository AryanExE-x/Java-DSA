package LAB_ASSIGNMENTS.MID_TERM_ASSIGNMENT;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(int accountNumber, String customerName, double balance, double interestRate) {
        super(accountNumber, customerName, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    // Overriding withdraw() to apply the minimum balance rule of a savings account.
    @Override
    public void withdraw(double amount) {
        if(amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        }
        else if(getBalance() - amount < 1000) {
            System.out.println("Withdrawal rejected: Savings Account must maintain minimum balance of Rs. 1000.");
        }
        else {
            setBalance(getBalance() - amount);
            System.out.println("Withdrawal successful. Current balance: " + getBalance());
        }
    }

    @Override
    public void displayAccountDetails() {
        System.out.println("Account Type: Savings Account");
        super.displayAccountDetails();
        System.out.println("Interest Rate: " + interestRate + "%");
    }
}