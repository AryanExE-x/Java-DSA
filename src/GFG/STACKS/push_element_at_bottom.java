package GFG.STACKS;

import java.util.Stack;

public class push_element_at_bottom {
    //push element at bottom- recursively
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10); //bottom
        st.push(20);
        st.push(30);
        st.push(40);  //top
        int el = 50;
        System.out.println(st);
        pushAtBottom(st,el);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
    }
    public static void reverse(Stack<Integer> st){
        if(st.size()==1) return;
        int  top = st.pop();
        reverse(st);
        pushAtBottom(st,top);
    }

    public static void pushAtBottom(Stack<Integer> st, int el){
        if(st.size()==0){
            st.push(el);  //ab bottom pe daaldo
            return;
        }
        int top = st.pop(); //top wala element nikaal lenge
        pushAtBottom(st,el);  //1 el kam ke saath stack ko bheja. call lagaya
        st.push(top); //joh nikala tha woh wapis daldo. and CALLBACK KRDO
    }
}
