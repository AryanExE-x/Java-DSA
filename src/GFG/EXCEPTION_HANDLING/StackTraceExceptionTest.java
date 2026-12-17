package GFG.EXCEPTION_HANDLING;

public class StackTraceExceptionTest {
    public static void main(String[] args) {
            try {
                level1();
            } catch (Exception o) {
                StackTraceElement[] stackTrace = o.getStackTrace();
                for(int i=0;i<stackTrace.length;i++){
                    System.out.println(stackTrace[i]);
                }
                
                // OR  o.printStackTrace();
            }
    }
    public static void level3(){
        int[] arr = new int[5];
        arr[5] = 10;
    }
    public static void level2(){
        level3();
    }
    public static void level1(){
        level2();
    }
}
