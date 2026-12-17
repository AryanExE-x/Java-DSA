package GFG.STACKS;

import java.util.Stack;

public class LC_155_minStack {
    Stack<Integer> st;
    Stack<Integer> minSt;
    public LC_155_minStack() {
        st = new Stack<>();
        minSt = new Stack<>();
    }
    public void push(int value) {
        st.push(value);
        if(minSt.size()==0 || value<minSt.peek()) minSt.push(value);
        else minSt.push(minSt.peek()); //agar value badi hui peek se toh waapis same peek push krdo
    }
    
    public void pop() {
        st.pop();
        minSt.pop();
    }
    
    public int top() {
        return st.peek();
    }
    
    public int getMin() {
        return minSt.peek();
    }
}
