package GFG.HASHMAPS_01;

import java.util.HashSet;
//time n space n
public class GFG_twoSum {
    public static boolean twoSumUsingHashSet(int[] arr, int target){
        HashSet<Integer> set = new HashSet<>();
        for(int el: arr){
            int rem = target-el;
            if(set.contains(rem)) return true;
            //check if the remaining sum is not in the set then add
            //and if u find the remaining sum part then return {true}
            set.add(el);
        }
        return false;
    }
}
