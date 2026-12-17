package GFG.HASHMAPS_01;

import java.util.HashMap;

public class Maps {
    public static void main(String[] args) {
        HashMap<String,Integer> map = new HashMap<>();
        map.put("Aryan",19); map.put("Ekansh",29); map.put("Harshit",49); map.put("Deepika",12);
        System.out.println(map); 
        System.out.println(map.size());
        System.out.println(map.remove("Deepika")); //12 return karega map.remove ka return type bhi int hai
        // System.out.println(map.remove(19));  wouldnt work
        System.out.println(map);
        System.out.println(map.get("Ekansh"));
        System.out.println("-------------");
        map.put("Aryan", 20);
        System.out.println(map); //replaces old Key with new value
        map.put("Araynnn", 20);
        System.out.println(map);
        map.put("Araynnn", 21);
        System.out.println(map);
        System.out.println(map.containsKey("Ekansh"));
        
        System.out.println("Keysettt   " + map.keySet());
        //Iterate using for each loop
        for(String key : map.keySet()){
            System.out.println(key + " " + map.get(key));
        }
    }
}
