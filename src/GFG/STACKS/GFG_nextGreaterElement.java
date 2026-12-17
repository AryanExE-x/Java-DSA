package GFG.STACKS;
import java.util.*;
public class GFG_nextGreaterElement {
    public ArrayList<Integer> nextLargerElement(int[] arr){
        int n = arr.length;
        int[] nge = new int[n];
        nge[n-1] = -1; //last element ke liye -1 hi hoga
        Stack<Integer> st = new Stack<>();
        st.push(arr[n-1]);  //stack mein last element push krdo pehle
        for(int i=n-2;i>=0;i--){ //2nd last se start kro check krna
            while(st.size()>0 && arr[i]>=st.peek()) st.pop();
            if(st.size()==0) nge[i] = -1;
            else nge[i] = st.peek();
            st.push(arr[i]);
        }
        ArrayList<Integer> ans = new ArrayList<>(n);
        for(int i=0;i<n;i++){
            ans.add(nge[i]);
        }
        return ans; 
    }
    
}
