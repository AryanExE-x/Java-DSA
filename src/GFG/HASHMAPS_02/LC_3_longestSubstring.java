package GFG.HASHMAPS_02;

import java.util.HashSet;

//!HARD LEETCODE QUESTION
// LONGEST SUBSTRING WITHOUT REPEATING CHARACTERS
public class LC_3_longestSubstring {

//we will use hashsets

//also if we have 2 pointers i and j
//then j-i gives from [i to j) not including j. note it***

    int longestUniqueSubstring(String s){
        //ulangwar
        HashSet<Character> set = new HashSet<>();
        int i=0; 
        int j=0;
        int maxLen=1;
        while(j<s.length()){
            char ch = s.charAt(j);
            if(!set.contains(ch)){
                set.add(ch);
                j++;
            }
            else{
                int len=j-1;
                maxLen=Math.max(maxLen,len);
                while(s.charAt(i)!=s.charAt(j)){
                    set.remove(s.charAt(i));
                    i++;
                }
                i++;
                j++;
            }
        }
        //while loop ke baad bhi ek baaar, incase j end pe chale gya and length valid ho
        int len=j-1;
        maxLen=Math.max(maxLen,len);
        return maxLen;
    }
}
