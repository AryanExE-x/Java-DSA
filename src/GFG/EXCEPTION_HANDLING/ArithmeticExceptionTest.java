package GFG.EXCEPTION_HANDLING;

public class ArithmeticExceptionTest {
    public static void main(String[] args) {
        int[] numerators = {10,20,30,40};
        int[] denominators = {1,2,0,4};
        for(int i=0;i<numerators.length+1;i++){
            try{
                System.out.println(divide(numerators[i],denominators[i]));
            } catch(ArrayIndexOutOfBoundsException e){
            System.out.println(e);
            System.out.println("Its going out of bounds, check range");
            }
        }
        System.out.println("Done");
    }
    public static int divide(int a, int b){
        try {
            return a/b;
        } catch (ArithmeticException e) {
            System.out.println(e);
            System.out.println("Arithmetic exception :(");
            return -1;
        } catch (NullPointerException e) {
            System.out.println("NullPointer exception :(");
            return -1;
        } catch(Exception e){
            System.out.println(e);
            System.out.println("Any other exception then execute this block");
            return -1;
        }
    }
}
