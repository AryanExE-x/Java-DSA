package LAB_ASSIGNMENTS.LabAssignment8;
import java.util.ArrayList;
import java.util.Scanner;


interface PaymentMethod{
    void processPayment(double amount) throws InvalidPaymentException;
    String getPaymentMethodName();
}

class InvalidPaymentException extends Exception{
    InvalidPaymentException(String message){
        super(message);
    }
}

class CreditCardPayment implements PaymentMethod{
    @Override
    public void processPayment(double amount)throws InvalidPaymentException{
        if(amount<=0){
            throw new InvalidPaymentException("Payment amount must be greater than zero!");
        }
        System.out.println("Credit Card Payment of Rs. "+amount+" processed successfully.");
    }

    @Override
    public String getPaymentMethodName(){
        return "Credit Card";
    }
}

class UPIPayment implements PaymentMethod{
    @Override
    public void processPayment(double amount)throws InvalidPaymentException{
        if(amount<=0){
            throw new InvalidPaymentException("Payment amount must be greater than zero!");
        }
        System.out.println("UPI Payment of Rs. "+amount+" processed successfully.");
    }

    @Override
    public String getPaymentMethodName(){
        return "UPI";
    }
}

public class Program3{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        ArrayList<PaymentMethod> payments=new ArrayList<>();
        ArrayList<Double> amounts=new ArrayList<>();

        System.out.print("Enter number of transactions: ");
        int n=sc.nextInt();

        for(int i=0;i<n;i++){
            System.out.println("\n===== Transaction "+(i+1)+" =====");
            System.out.println("1. Credit Card");
            System.out.println("2. UPI");
            System.out.print("Choose payment method: ");
            int choice=sc.nextInt();

            PaymentMethod payment;

            if(choice==1){
                payment=new CreditCardPayment();
            }
            else if(choice==2){
                payment=new UPIPayment();
            }
            else{
                System.out.println("Invalid payment method!");
                continue;
            }

            System.out.print("Enter payment amount: ");
            double amount=sc.nextDouble();

            payments.add(payment);
            amounts.add(amount);

            System.out.println("Transaction stored successfully!");
        }

        System.out.println("\n===== PAYMENT PROCESSING =====");

        for(int i=0;i<payments.size();i++){
            PaymentMethod payment=payments.get(i);

            System.out.println("\nPayment Method: "+payment.getPaymentMethodName());

            try{
                payment.processPayment(amounts.get(i));
            }
            catch(InvalidPaymentException e){
                System.out.println("Payment Failed: "+e.getMessage());
            }
        }

        System.out.println("\nAll transactions processed.");

        sc.close();
    }
}