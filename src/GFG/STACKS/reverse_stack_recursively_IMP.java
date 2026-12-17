package GFG.STACKS;

import java.util.Stack;

public class reverse_stack_recursively_IMP {

    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10); // bottom
        st.push(20);
        st.push(30);
        st.push(40); // top

        System.out.println(st);

        reverse(st);

        System.out.println(st);
    }

    public static void reverse(Stack<Integer> st) {
        if (st.size() <= 1)
            return;
        int top = st.pop();
        reverse(st);
        pushAtBottom(st, top);
    }

    public static void pushAtBottom(Stack<Integer> st, int el) {
        if (st.size() == 0) {
            st.push(el);
            return;
        }
        int top = st.pop();
        pushAtBottom(st, el);
        st.push(top);
    }
}