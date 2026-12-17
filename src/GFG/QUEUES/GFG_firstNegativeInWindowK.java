package GFG.QUEUES;
//!HARD LEETCODE QUESTION
import java.util.*;
public class GFG_firstNegativeInWindowK { //first negative element in every widnow of K elements
    public static List<Integer> firstNegIntList(int[] arr,int k)  {
                             // IDEA: Total Windows = (n-k+1);
        //pehle saare negative elements ko unke index ke saath pair banake rough mein likhlo in a queue
        //now use 'SLIDING WINDOW', ek time pe window mein check kro from {i to i+k-1}.
        //if that index in the queue lies between {i to i+k-1}, add to the list, otherwise pop from the queue
        //keep moving the window further
        //HACK: "EDGE CASE AT LAST REMEMBER ****". 
        
        int n = arr.length;
        List<Integer> ans = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<n;i++){
            if(arr[i]<0) q.add(i);
        }
        for(int i=0;i<n-k+1;i++){
            //window is from i to i+k-1
            while(q.size()>0 && q.peek()<i) q.remove();
            if(q.size()>0 && q.peek()<=i+k-1) ans.add(arr[q.peek()]);
            else ans.add(0);
        }

        return ans;
    
    }
    public static void main(String[] args) {

        
        
    }
}
