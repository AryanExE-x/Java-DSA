package GFG.HASHMAPS_01;

import java.util.ArrayList;
import java.util.HashSet;

public class GFG_missingElementInRange {
    public ArrayList<Integer> missingRange(int[] arr, int low , int high){
        ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int el : arr) set.add(el); //saare elements ko daaldo. also set mein uniquely store honge
        for(int i=low;i<=high;i++){  //range mein check kro if the element is present or not
            if(!set.contains(i)) ans.add(i); //agar nahi mila set mein toh ans mein daaldo
        }
        return ans;
    }

    //time comp- O(n+(hi-lo))
    //space comp- O(n)
}
