package GFG.BINARY_TREES_02;

import java.util.*;

public class GFG_pre_in_post_Iterative {  //stack is must
    public ArrayList<Integer> preOrder(Node root){
        //root ko dalo pop kro child ko push kro. repeat the process...
        //pehle right child fir left child- inko stack mein push kro(Right first then left), and pop krke print krdo
        //otherwise ROOT RIGHT LEFT(reverse Preorder)-> iss order mein print hoga. cuz stack is LIFO. we need left to pop first 

        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()){
            Node top = st.pop();
            ans.add(top.val);
            if(top.right!=null) st.push(top.right);
            if(top.left!=null) st.push(top.left);
        }
        return ans;
    }

    // "Reverse Preorder"
    // Root Right Left
    // "Postorder"
    // Left Right Root

    public ArrayList<Integer> PostOrder(Node root){
        ArrayList<Integer> ans = new ArrayList<>();
        Stack<Node> st = new Stack<>();
        st.push(root);
        while(!st.isEmpty()){
            Node top = st.pop();
            ans.add(top.val);
            if(top.left!=null) st.push(top.left); //first left then right. so that we get 'reverse preorder'. "root right left"
            if(top.right!=null) st.push(top.right);
        }
        Collections.reverse(ans);
        return ans;
    }

    public ArrayList<Integer> InOrder(Node root){
        
    }
}
