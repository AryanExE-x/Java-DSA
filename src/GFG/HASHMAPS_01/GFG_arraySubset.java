package GFG.HASHMAPS_01;
import java.util.HashMap;
public class GFG_arraySubset { //task to determine that b is a subset of a or not
    public boolean BsubsetOfA(int[] a, int[] b){
        HashMap<Integer,Integer> aMap = new HashMap<>();
        HashMap<Integer,Integer> bMap = new HashMap<>();
        for(int el : a){
            if(aMap.containsKey(el)){ //already present hai element
                int freq = aMap.get(el);
                aMap.put(el, freq+1); //keep on increasing frequency as you keep finding it again n again
            }
            else aMap.put(el,1); //otherwise set the frequency as 1 
        }
        for(int el : b){
            if(!aMap.containsKey(el)) return false; //agar b ka element a mein hai hi nhi then obv b is not subset of a
            if(bMap.containsKey(el)){ //already present hai element
                int freq = bMap.get(el);
                bMap.put(el, freq+1); //keep on increasing frequency as you keep finding it again n again
            }
            else bMap.put(el,1); //otherwise set the frequency as 1 
        }
        for(int el : bMap.keySet()){  //check*** imp condition check for b to be a subset of a
            int bFreq = bMap.get(el);
            int aFreq= aMap.get(el);
            if(aFreq<bFreq) return false; //b mein zyada baar repeat hora same element, a mein kum baar
        }
        return true;
    }
}
