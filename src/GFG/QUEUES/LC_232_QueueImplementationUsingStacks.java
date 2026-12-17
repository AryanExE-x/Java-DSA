package GFG.QUEUES;

import java.util.Stack;

public class LC_232_QueueImplementationUsingStacks { //push efficient approach
    Stack<Integer> st = new Stack<>();
    Stack<Integer> helper = new Stack<>();
    
    public void push(int x) {  //O(1) 
        st.push(x);
    }
    
    public int pop() {  //O(n) with AS- O(n)
        //st ka bottom remove
        while(st.size()>1){
            helper.push(st.pop());
        }
        int front=st.pop();
        while(helper.size()>0){
            st.push(helper.pop());
        }
        return front;
    }
    
    public int peek() { //O(n) with AS- O(n)
        //st ka bottom print
        while(st.size()>1){
            helper.push(st.pop());
        }
        int front=st.peek();
        while(helper.size()>0){
            st.push(helper.pop());
        }
        return front;
    }
    
    public boolean empty() {
        return (st.size()==0);
    }
}
