package GFG.HASHMAPS_01;

import java.util.HashMap;

public class LC_242_validAnagram {
    public boolean isAnagram(String s, String t) {
        if(s.length()!=t.length()) return false;  //imp***
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        //string s ke elements ko map mein daalo
        //traverse on t and then check
        //jaise hi char milte rhe freq-1 krke map mein daalte raho
        //agar char khatam hojaye loop khatam hojaye then return true
        //koi prob aaye toh false krdo ezpz

        for(int i=0;i<t.length();i++){
            char ch = t.charAt(i);
            if(!map.containsKey(ch)) return false;
            int freq = map.get(ch);
            if(freq==0) return false;
            map.put(ch,map.get(ch)-1);
            //map.put(ch,freq-1);
        }
        return true;
    }
}
