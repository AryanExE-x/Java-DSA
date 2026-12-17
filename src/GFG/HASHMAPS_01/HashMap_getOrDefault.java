package GFG.HASHMAPS_01;

import java.util.HashMap;

public class HashMap_getOrDefault {
    void getOrDefault(int[]arr){
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int el : arr){
            if(map.containsKey(el)){ //if already exists
                int freq = map.get(el);
                map.put(el,freq+1);
                //or
                //map.put(el,map.get(el)+1);
            }
            else{ //if not present
                map.put(el,1);

            }
        }
        for(int el : arr){
            if(!map.containsKey(el)){ //if not present
                map.put(el,1);
            }
            else //if already exists
                map.put(el,map.get(el)+1);
        }

        //NOW GET OR DEFAULT *******************************
        for(int el : arr){
            map.put(el,map.getOrDefault(el,0)+1);
        }
        //agar el map ke andar nikla then:
        //getOrDefault acts as map.get(el). therefore it comes as map.put(el,map.get(el)+1)
        //agar nahi nikla then:
        //it acts as 0. therefore it comes as map.put(el,(0)+1)
    }
}
