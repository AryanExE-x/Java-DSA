package GFG.HASHMAPS_01;

//HASHSET- used for questions to return values/freq

import java.util.HashSet;
//HashSet- TC O(1) Space O(n) add search remove
//TreeSet- TC O(logn) add search remove       ordered set

public class Hashsets {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();
        set.add(10); set.add(20); set.add(30); set.add(40); set.add(50); set.add(10); //set has unique numbers only
        System.out.println(set.size());  
        System.out.println(set.contains(20));  
        System.out.println(set.contains(22));  
        System.out.println("--");
        System.out.println(set.remove(40)); // prints nothing
        set.remove(20);
        System.out.println(set.contains(20));  
        System.out.println(set.size());  
        System.out.println(set);

        for(int el : set){
            System.out.print(el + " ");
        }
        System.out.println();
        for(int el : set){ //this would not work
            el*=2;
            System.out.print(el + " ");
        }
        for(int el : set){
            // set.remove(el); //this will throw error  ConcurrentModificationException
        }
    }
}
