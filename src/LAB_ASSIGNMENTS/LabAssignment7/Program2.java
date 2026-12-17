package LAB_ASSIGNMENTS.LabAssignment7;


import java.util.Scanner;

class InsufficientTenureException extends Exception {
    InsufficientTenureException(String msg) {
        super(msg);
    }
}

class InsufficientDepositException extends Exception {
    InsufficientDepositException(String msg) {
        super(msg);
    }
}

public class Program2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter deposit amount: ");
        double amount = sc.nextDouble();

        System.out.print("Enter tenure in months: ");
        int tenure = sc.nextInt();

        try {
            try {
                if (tenure < 12){
                    throw new InsufficientTenureException("Tenure must be at least 12 months");
                }
            } 
            catch (InsufficientTenureException e) {
                System.out.println("Condition violated: " + e.getMessage());
            }

            if (amount < 50000)
                throw new InsufficientDepositException("Deposit must be at least Rs. 50000");
 

            if (tenure >= 12 && amount >= 50000) {
                double maturity = amount + (amount * 7.5 * tenure) / (100 * 12);
                System.out.printf("Maturity Amount: Rs. %.2f%n", maturity);
            }
            } 
        catch (InsufficientDepositException e){
            System.out.println("Condition violated: " + e.getMessage());
        }

        sc.close();
    }
}
