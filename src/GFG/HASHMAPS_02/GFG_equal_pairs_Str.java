package GFG.HASHMAPS_02;

import java.util.HashMap;

public class GFG_equal_pairs_Str {
    long equalPairs(String s){
        //AANANYA- 4+4+4+4+2+2+1
        //Ananya- 3+3+3+2+2+1
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            // if(map.containsKey(ch)){
            //     int freq = map.get(ch);
            //     map.put(ch, freq+1);
            // }
            // else map.put(ch, 1);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
            
        long pairs=0;
            for(char ch : map.keySet()){
            long freq = map.get(ch);
            pairs += freq*freq;
        }
        return pairs;
    }
}
