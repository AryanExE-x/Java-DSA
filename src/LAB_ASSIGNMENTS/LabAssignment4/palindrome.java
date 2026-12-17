package LAB_ASSIGNMENTS.LabAssignment4;

public class palindrome {
    static void main(String[] args) {
        int n=12321;
        int rev=0;
        int temp=n;
        while(temp!=0){
            int lastDigit=temp%10;
            rev=rev*10+lastDigit;
            temp=temp/10;
        }
        if(temp==n) System.out.println("palindrome");
        else{
            System.out.println("not a palindrome");
        }
    }
}
