package GFG.STACKS;

import java.util.Stack;

public class LC_503_nextGreaterElementII {
    public int[] nextGreater(int[] arr){
        int n=arr.length;
        int[] nge= new int[n];
        Stack<Integer> st = new Stack<>();

        for(int i=n-1;i>=0;i--){
            st.push(arr[i]); //reverse st pushing
        }
        for(int i=n-1;i>=0;i--){ //last el to 1st
            while(st.size()>0 && arr[i]>=st.peek()) st.pop();
            if(st.size()==0) nge[i]=-1;
            else nge[i]=st.peek();
            st.push(arr[i]);
        }
        return nge;
    }
}
