package GFG.EXCEPTION_HANDLING;

public class FinallyTest {
    public static void main(String[] args) {
        System.out.println(divide(1,0));
    }
    public static int divide(int a, int b){
        try {
            System.out.println("inside try block");
            return a/b;
        } catch (Exception e) {
            System.out.println(e);
            System.out.println("Exception caught");
            return -1;
        } finally {
            System.out.println("inside finally block");
        }
    }
}
