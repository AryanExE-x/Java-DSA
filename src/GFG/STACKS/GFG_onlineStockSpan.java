package GFG.STACKS;

import java.util.ArrayList;
import java.util.Stack;

class Pair{
    int val;
    int idx;
    Pair(int val,int idx){
        this.val=val;
        this.idx=idx;
    }
}
public class GFG_onlineStockSpan {
    public ArrayList<Integer> calculateSpan(int[] arr){
            int n=arr.length;
            int[] span = new int[n];
            span[0] = 1;
            Stack<Pair> st =  new Stack<>();
            Pair p = new Pair(arr[0], 0);
            st.push(p);
            for(int i=1;i<n;i++){
                while(!st.isEmpty() && arr[i]>=st.peek().val) st.pop();  //st.size()>0 can be written as !st.isEmpty()
                if(st.isEmpty()) span[i] = i-(-1);  //st.size()==0 can be written as st.isEmpty()
                else span[i]= i - st.peek().idx;
                st.push(new Pair(arr[i],i));
            }
            ArrayList<Integer> ans = new ArrayList<>();
            for(int i=0;i<n;i++){
                ans.add(span[i]);
            }
            return ans;
    }
    
}
