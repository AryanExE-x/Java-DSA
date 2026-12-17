package GFG.EXCEPTION_HANDLING.Slides;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;

public class WriteData {
    public static void main(String[] args) throws IOException {
        File file = new File("Score.txt");
        if(file.exists()){
            System.out.println("File already exists");
            System.exit(1);
        }
        PrintWriter output = new PrintWriter(file);
        output.print("Aryan");
        output.println(90);
        output.print("Ekansh");
        output.println(199);

        output.close();
    }
}
