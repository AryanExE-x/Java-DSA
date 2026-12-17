package GFG.QUEUES;
import java.util.*;
public class reverseFirstKelementsQueue {
    public static void reverseFirstK(Queue<Integer> q,int k){
        Stack<Integer> st = new Stack<>();
        int size = q.size();
        for(int i=0;i<k;i++){ //k times nikaal ke stack mein daalo
            st.push(q.remove());
        }
        for(int i=0;i<k;i++){ //waapis stack se nikaalke, rear se queue mein daala
            q.add(st.pop());
        } //k first elements reverse hogye... but rear mein added hai so..

        for(int i=0;i<size-k;i++){ //size-k times queue mein hi nikaal ke daaldo
            q.add(q.remove());
        }
    }

}
