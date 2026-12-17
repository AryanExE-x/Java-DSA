package GFG.EXCEPTION_HANDLING;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class tryWithTest {
    public static void main(String[] args) {
        try(BufferedReader reader = new BufferedReader(new FileReader("abc.txt"))) {  //class inside paranthesis in try()
            
        } catch (IOException e) {
            System.out.println("IO Exception caught: " + e + " .... " + e.getMessage());
        }
    }
}
