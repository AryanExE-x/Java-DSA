package GFG.QUEUES;

import java.util.*;

//OPTIMIZE: TC- O(n) AS- O(n)
public class reverseQueue {
    public static void reverse(Queue<Integer> q){
        int size = q.size();
        Stack<Integer> st = new Stack<>();
        for(int i=0;i<size;i++){  //queue se nikaalo stack mein daalo
            st.push(q.remove());
        }
        for(int i=0;i<size;i++){  //stack se nikaalo queue mein daalo
            q.add(st.pop());
        }
    }
}
