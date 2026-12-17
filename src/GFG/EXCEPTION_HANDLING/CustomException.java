package GFG.EXCEPTION_HANDLING;

class InsufficientFundsException extends Exception{
    private double amount;
    public InsufficientFundsException(double amount){
        super("Poor guy");
  
        this.amount=amount;
    }
    public double getAmount(){
        return amount;
    }

    //TOOD: instead of constructor, we can use toString also
    // @Override 
    // public String toString(){
    //     return "hahahah no money";
    // }
}

class BankAccount{
    private double balance;

    public BankAccount(double balance){
        this.balance=balance;
    }

    public void withdraw (double amount) throws InsufficientFundsException{
        if(amount>balance){
            throw new InsufficientFundsException(amount);
        }
        balance-=amount;
    }
}

public class CustomException {
    public static void main(String[] args) {
        BankAccount bankAccount =  new BankAccount(1000);
        try {
            bankAccount.withdraw(2000); 
        } catch (InsufficientFundsException e) {
            System.out.println(e);
            System.out.println(e.getAmount());
            System.out.println(e.getMessage());
        }
    }
}
