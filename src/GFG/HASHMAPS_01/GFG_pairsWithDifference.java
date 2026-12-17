package GFG.HASHMAPS_01;

import java.util.HashMap;

public class GFG_pairsWithDifference {
    public int countPairs(int[] arr,int k){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int el : arr){
            if(map.containsKey(el)){ //if it already exists in the map
                int freq = map.get(el); //stores value of the key "el".
                map.put(el, freq+1);
            }
            else  //[   !map.containsKey(el)   ] not present in the map then set freq as 1 for the specific element
                map.put(el,1);
        }

        int pairs=0;
        //1 1 1 1 1 4 4 4 1 -2 -2    k = 3   hashmap = (1,6) (4,3) (-2,2) key,freq
        //dekhenge map mein rem1 rem2 hai ya nhi
        //agar hai toh 1 ka count aur 4 ka count multiply hoga na bcoz utne pairs honge

        for(int el : map.keySet()){ //we need s such that el-something=k or something-el=k. so just basic maths el-k=s || s=k+el
            int rem1 = el-k;
            int rem2 = el+k;
            if(map.containsKey(rem1)) pairs += ((map.get(el))*(map.get(rem1)));
            if(map.containsKey(rem2)) pairs += ((map.get(el))*(map.get(rem2)));
        }
        pairs/=2; //double baar hojayega kyuki
        return pairs;

    }
}
