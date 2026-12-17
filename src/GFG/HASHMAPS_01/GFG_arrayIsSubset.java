package GFG.HASHMAPS_01;

import java.util.HashMap;

public class GFG_arrayIsSubset {   //METHOD 2
    public boolean BsubsetOfA(int[] a, int[] b){
        HashMap<Integer,Integer> aMap = new HashMap<>();
        for(int el : a){
            if(aMap.containsKey(el)){ //already present hai element
                int freq = aMap.get(el);
                aMap.put(el, freq+1); //keep on increasing frequency as you keep finding it again n again
            }
            else aMap.put(el,1); //otherwise set the frequency as 1 
        }
        for(int el : b){  //check***  check for b to be a subset of a
            if(!aMap.containsKey(el)) return false;
            int freq = aMap.get(el);
            if(freq==0) return false;
            aMap.put(el,freq-1);
        }
        return true;
    }
}
