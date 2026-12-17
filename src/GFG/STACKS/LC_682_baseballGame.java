package GFG.STACKS;

import java.util.Stack;

public class LC_682_baseballGame  {
    public int calPoints(String[] operations) {
    int n = operations.length;
    Stack<Integer> st = new Stack<>();
    for(int i=0;i<n;i++){
        String s = operations[i];
        if(s.equals("C")) st.pop();
        else if(s.equals("D")) st.push(2*st.peek());
        else if(s.equals("+")){
            int top = st.pop();
            int top2 = st.peek(); //we can also pop. but then we will have to push it again. so no need
            // int top2=st.pop();
            int sum = top+top2;
            // st.push(top2);
            st.push(top);
            st.push(sum);
        }
        else st.push(Integer.parseInt(s)); //agar number hi hai. string se int mein convert krke push krdo stack mein.
    }
    int sum =0;
    while(!st.isEmpty()){ //or st.size()>0
        sum+=st.pop();
    }
    return sum;
}
}
