package GFG.EXCEPTION_HANDLING;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Checked_Exception_FileReader {
    public static void main(String[] args) throws FileNotFoundException {
        // try {
        //     FileReader fileReader = new FileReader("a.txt");  //checked exception

        // } catch (Exception e) {
        // } 
        //OPTIMIZE: OR use "throws" keyword in the method
        method2();
    }

    public static void method2() throws FileNotFoundException{ //necessary to use throws
        method1();
    }

    public static void method1() throws FileNotFoundException{
        try{
            FileReader fileReader = new FileReader("a.txt");
        } catch(FileNotFoundException e){
            System.out.println("File not found");
            System.out.println(e.getMessage());
            System.out.println(e);
            throw new FileNotFoundException("OOPSSS");
        }

    }
}
