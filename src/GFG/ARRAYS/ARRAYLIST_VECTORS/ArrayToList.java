package GFG.ARRAYS.ARRAYLIST_VECTORS;
import java.util.*;

public class ArrayToList {
    public static void main(String[] args) {

        //convert array to arrayList
        
        String[] arr = {"red","blue","green"};
        ArrayList<String> list = new ArrayList<>(Arrays.asList(arr));
        System.out.println(Collections.max(list));
        System.out.println(Collections.min(list));
        System.out.println(list);

        //now we have array list as list-> [red,blue,green]

        String[] convertToArray = new String[list.size()];
        list.toArray(convertToArray);

        for(String el: arr){
            System.out.print(el + " ");
        }
        System.out.println();
    }
}
