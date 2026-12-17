package GFG.QUEUES;

import java.util.LinkedList;
import java.util.Queue;

public class LC_225_ImplementStackUsingQueues2 { //pop efficient approach
    Queue<Integer> q = new LinkedList<>();
        
    public void push(int x) { //O(n)
        //q ke front pe add krna
        q.add(x);
        int n = q.size();
        for(int i=1;i<=n-1;i++){
            q.add(q.remove());
        }
    }
    
    public int pop() { //O(1)
        return q.remove();
    }
    
    public int top() { //O(1)
        return q.peek();
    }
    
    public boolean empty() {
        return (q.size()==0);
    }
}
