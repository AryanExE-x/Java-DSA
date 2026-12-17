package GFG.STACKS;

import java.util.Stack;
// For problems asking:
// "What is the next/previous smaller/greater VALUE?"
// You can often store values.

// For problems asking:
// "How wide is the range between smaller elements?"
// you generally need indices.

public class GFG_maximalRectangle {
    public int largestRectangleArea(int[] arr) {
            int n = arr.length;
            Stack<Integer> st = new Stack<>();
            
            //next smaller element
            int[] nse = new int[n];
            st.push(n-1);
            nse[n-1]=n;
            for(int i=n-2;i>=0;i--){
                while(st.size()>0 && arr[i]<=arr[st.peek()]) st.pop();
                if(st.size()==0){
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
                int area= arr[i]*(nse[i]-pse[i]-1);
                maxArea=Math.max(maxArea,area);
            }
            return maxArea;
        }
    public int maxArea(int[][] mat){
        int m = mat.length;
        int n = mat[0].length;
        for(int i=1;i<m;i++){ //2nd row se
            for(int j=0;j<n;j++){
                if(mat[i][j]==1) mat[i][j] += mat[i-1][j];
            }
        }
        int max=0;
        for(int[] row : mat){
            int area=largestRectangleArea(row);
            max=Math.max(max,area);
        }
        return max;
    }
}
