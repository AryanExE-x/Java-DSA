package GFG.HASHMAPS_01;

import java.util.HashMap;

public class GFG_mostFrequentCharacter {
    public char getMaxOccuringChar(String s){
        HashMap<Character,Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i); 
            if(map.containsKey(ch)){ //agar map mein pehle se hi hai woh character
                int freq = map.get(ch); //uski frequency nikaalo
                map.put(ch,freq+1); //joh bhi freq aaye usse ek zyada set krdo..this overwrites
            }
            else map.put(ch, 1); //agar nhi hai toh uski frequency 1 set krdo
        }
        int maxFreq=0; //initially set it as 0
        for(char ch : map.keySet()){ //travel hashmap again
            int freq = map.get(ch); //to compare freq with max freq
            if(freq>maxFreq){ //first check if freq exceeds maxFreq. if yes then update maxfreq
                maxFreq=freq; //update maxFrequency
            }
        }
        char ans = 'z'; //now we are going to find the final answer. initially set it to largestCharacter
        for(char ch : map.keySet()){ //travel hashmap again
            int freq = map.get(ch); //to compare freq with max freq
            if(freq==maxFreq && ch<=ans){ //if the maxfrequency matches the freq. then check lexicographically
                ans=ch; //if ch is smaller then update ans. we need the smallest char lexicographically
            }
        }
        //'we could just use one foreach loop using ||' (OR) since its forloop1+forloop2. think it from discreteMath persp.

        return ans; //returns lexicographically smallest most frequent character
    }
}
