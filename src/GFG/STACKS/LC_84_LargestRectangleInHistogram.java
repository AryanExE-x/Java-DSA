package GFG.STACKS;
//!HARD LEETCODE QUESTION

import java.util.Stack;

// pse and nse - store indices krne hai of the elements 

public class LC_84_LargestRectangleInHistogram {
        public int largestRectangleArea(int[] arr) {
            int n = arr.length;
            Stack<Integer> st = new Stack<>();
            //next smaller element
            int[] nse = new int[n];
            st.push(n-1); //index hi push krna hai
            nse[n-1]=n; //indices store kraane hai
            for(int i=n-2;i>=0;i--){
                while(st.size()>0 && arr[i]<=arr[st.peek()]) st.pop(); //arr ke element se bade elements ko pop krdo
                if(st.size()==0){ //koi bacha hi nhi current se chota element in the stack toh THERE EXISTS NO NSE==[-1] idx=n
                    nse[i] = n;
                } 
                else{
                    nse[i]=st.peek();
                }
                st.push(i);
            }
            while(st.size()>0) st.pop(); //stack empty krdo

            //previous smaller element
            int[] pse = new int[n];
            pse[0]=-1;
            st.push(0);
            for(int i=1;i<=n-1;i++){
                while(st.size()>0 && arr[i]<=arr[st.peek()]) st.pop();
                if(st.size()==0){
                    pse[i] = -1;
                } 
                else{
                    pse[i]=st.peek();
                }
                st.push(i);
            }
            int maxArea= 0;
            for(int i=0;i<n;i++){
                int area= arr[i]*(nse[i]-pse[i]-1);  //heights[i] * ((nse[i] - pse[i])-1)
                //eg- 0 1 2 3 4 5 6 7 8
                //index 7 - index 2 how many elements
                // 7-2=5.   i.e->  7 - 2 - (-1) = 4
                // 0 1 2    3 4 5 6     7
                maxArea=Math.max(maxArea,area);
            }
            return maxArea;
        }
    
}
