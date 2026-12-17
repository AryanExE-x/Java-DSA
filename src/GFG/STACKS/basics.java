package GFG.STACKS;

import java.util.Stack;

public class basics {
    static void main(String[] args) {
        Stack<String> st = new Stack<>();
//        st.pop()   underflow. empty stack exception
        st.push("aryan");
        st.push("harshit");
        st.push("medhansh");
        st.push("abhinav");
        System.out.println(st.size());
        System.out.println(st); //A.S - O(n)
        st.pop();
        System.out.println(st + " " + st.size());
        System.out.println(st.peek());
        System.out.println(st.pop());  //it returns topmost element and then removes it
        String s = st.pop();
        System.out.println(s);
        System.out.println(st.isEmpty());
        System.out.println(st.size()==0);

        //*traversing a stack
        st.push("ekansh");
        st.push("agrim");
        st.push("novesh");
        st.push("anant");
        System.out.println("stack 1 " + st);
        System.out.println("-------LOOP 1 TRAVERSAL");
        Stack<String> st2= new Stack<>();
        while(st.size()>0){
            String top =st.pop();
            //niche wale loop mein laga diya toh bottom top print hoga
            System.out.println(top); //top to bottom print hoga
            st2.push(top);
        }
        System.out.println("stack 1" + st);
        System.out.println("stack 2 " + st2); //reverse
        while(st2.size()>0){
            st.push(st2.pop());

        }
        System.out.println("------------");
        System.out.println(st2);
        System.out.println(st);
        System.out.println("index- 0   1   2   3   4   ");

        //*peak, add , remove at any position
//        *get(index=2)
        int index=2;
        while(st.size()>index+1){
            st2.push(st.pop());
        }
        System.out.println(st.peek());

    }
}
