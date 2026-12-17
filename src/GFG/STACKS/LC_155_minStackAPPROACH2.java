package GFG.STACKS;

import java.util.Stack;
//!HARD LEETCODE QUESTION
public class LC_155_minStackAPPROACH2 {
    Stack<Long> st;
    long min;
    public LC_155_minStackAPPROACH2() {
        st = new Stack<>();
        min=Long.MAX_VALUE;
    }
    
    public void push(int value) {
        long val = (long) value;
        if(st.size()==0) min = val;
        if(val>min) st.push(val);
        else { //stack mein fake value daalo
            st.push(val + (val-min));
            min = val;
        }
    }
    
    public void pop() {
        if(st.peek()>=min) st.pop();
        else{ //locha hai st.peek()<min , minimum roll back karo
            min = min + (min - st.peek());
            st.pop();
        }
    }
    
    public int top() {
        long a = st.peek();
        if(a>=min) return (int)a;
        else{ //locha hai st.peek()<min , minimum roll back karo  
            return (int)min;
        }
    }
    
    public int getMin() {
        return (int)min;
    }
    
}
