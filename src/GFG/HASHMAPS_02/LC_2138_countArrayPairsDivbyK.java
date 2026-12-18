package GFG.HASHMAPS_02;
//!HARD LEETCODE QUESTION

import java.util.HashMap;

//'GFG QUESTION' - "THIS IS SUM INSTEAD OF PRODUCT. ON LEETCODE ITS DIFF"
//IMPORTANT***
//if sum of 2 numbers is divisible by k, then (1st number %k) + (2nd number %k) == {k}
//eg- k=5, 13+17=30, then 3+2=5
//special case- if k=5, 15+35=50, then 0+0!=5

//CASE TO DEAL WITH***
//if k is odd, its fine
//but if k is even then we need to deal w another special case otherwise big blunder cld occur

public class LC_2138_countArrayPairsDivbyK {
    public static long countPairs(int[] arr, int k){
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int el : arr){
            int x = el%k;
            map.put(x, map.getOrDefault(x,0)+1);
        }
        long pairs=0;
        //check for zero remainders
        long zeroCount= map.getOrDefault(0,0);
        pairs+= zeroCount*(zeroCount-1)/2; // nc2= n*(n-1)/2;
        map.remove(0);

        //check for k/2 remainders
        if(k%2==0 && map.containsKey(k/2)){
            long halfCount=map.get(k/2);
            pairs+=halfCount*(halfCount-1)/2;
            map.remove(k/2);
        }
        pairs*=2;

        for(int key : map.keySet()){
            int rem = key-k;
            if(map.containsKey(rem)){
                pairs+=(map.get(key)*map.get(rem));
            }
        }
        pairs/=2;
        return pairs;
    
    }
    
}

//'LEETCODE QUESTION'- "THIS IS PRODUCT INSTEAD OF SUM"
class Solution {
    public static int gcd(int a, int b){
        if(b==0) return a;
        return gcd(b,a%b);
    }

    public static long countPairs(int[] arr, int k){
        HashMap<Integer,Integer> map = new HashMap<>();

        long pairs=0;

        for(int el : arr){
            int x = gcd(el,k);

            for(int key : map.keySet()){
                if((long)x*key%k==0){
                    pairs+=map.get(key);
                }
            }

            map.put(x,map.getOrDefault(x,0)+1);
        }

        return pairs;
    }
}
