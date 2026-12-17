package LAB_ASSIGNMENTS.LabAssignment7;
import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToList {
    public static void main(String[] args) {
        String[] arr = {"red","blue","green"};
        ArrayList<String> list = new ArrayList<>(Arrays.asList(arr));
        System.out.println(list);

        //now we have array list as list-> [red,blue,green]

        String[] convertToArray = new String[list.size()];
        list.toArray(convertToArray);

        for(String el: convertToArray){
            System.out.print(el + " ");
        }
        System.out.println();
    }
}
