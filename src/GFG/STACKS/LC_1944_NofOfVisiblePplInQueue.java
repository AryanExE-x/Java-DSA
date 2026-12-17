package GFG.STACKS;
//!HARD LEETCODE QUESTION
import java.util.Stack;

public class LC_1944_NofOfVisiblePplInQueue {
    public int[] numberOfVisiblePeopleInQueue(int[] arr){
        int n = arr.length;
        Stack<Integer> st = new Stack<>();
        int[] ans = new int[n];
        st.push(arr[n-1]); //push the last person to the stack
        ans[n-1]=0;  //last person cant see anyone
        for(int i=n-2;i>=0;i--){
            int count=0;
            while(st.size()>0 && st.peek()<=arr[i]){
                count++;
                st.pop();
            }
            if(st.size()>0) count++; //VERY VERY IMPORTANT. this is for greater person in height
            ans[i]=count;
            st.push(arr[i]);
        }
        return ans;
    }
}
