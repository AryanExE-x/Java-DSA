package GFG.HASHMAPS_01;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class rough {
    public static int countEl(int[] arr){
        HashSet<Integer> hs = new HashSet<>();
        for(int el : arr){
            hs.add(el);
        }
        return hs.size();
    }

    public static boolean twoSum(int[] arr, int target){
        HashSet<Integer> set = new HashSet<>();
        for(int el : set){
            int rem = target-el;
            if(set.contains(rem)) return true;
            set.add(el);
        }
        return false;
    }

    public static ArrayList<Integer> missingElementsinRange(int[] arr, int low, int high){
        ArrayList<Integer> ans = new ArrayList<>();
        HashSet<Integer> set = new HashSet<>();
        for(int el : arr){
            set.add(el);
        }

        for(int i=low;i<=high;i++){
            if(!set.contains(i)) 
                ans.add(i);
        }
        return ans;

    }

    public static char maxOccuring(String s){
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch)){
                int freq = map.get(ch);
                map.put(ch, freq+1);
            }
            else map.put(ch, 1);
        }
        int maxFreq=0;
        for(char ch : map.keySet()){
            int freq = map.get(ch);
            if(freq>maxFreq){
                maxFreq=freq;
            }
        }
        char ans='z';
        for(char ch : map.keySet()){
            int freq = map.get(ch);
            if(freq==maxFreq && ch<=ans){
                ans=ch;
            }
        }
        return ans;
    } 

    public static boolean isSubset(int[] arr,int[] brr){
        HashMap<Integer,Integer> aMap=new HashMap<>();
        HashMap<Integer,Integer> bMap=new HashMap<>();
        for(int el : arr){
            if(aMap.containsKey(el)){
                int freq = aMap.get(el);
                aMap.put(el, freq+1);
            }
            else aMap.put(el, 1);
        }
        for(int el : brr){
            if(!aMap.containsKey(el)) return false;
            if(bMap.containsKey(el)){
                int freq = bMap.get(el);
                bMap.put(el, freq+1);
            }
            else bMap.put(el, 1);
        }
        for(int el : bMap.keySet()){
            int afreq = aMap.get(el);
            int bfreq = bMap.get(el);
            if(bfreq>afreq) return false;
        }
        return true;
    }


    public static void main(String[] args){
        HashMap<String,Integer> map = new HashMap<>();

    }
}
