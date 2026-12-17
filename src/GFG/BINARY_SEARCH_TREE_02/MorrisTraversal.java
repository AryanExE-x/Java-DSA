package GFG.BINARY_SEARCH_TREE_02;

import java.util.ArrayList;

//TC- O(n)
//A.S- O(1)
public class MorrisTraversal {
        ArrayList<Integer> inOrder(Node root){
            ArrayList<Integer> ans = new ArrayList<>(); //instead we can js print also
            Node curr = root;
            while(curr!=null){
                if(curr.left!=null){
                    // find pred and do the work
                    Node pred = curr.left;
                    while(pred.right!=null && pred.right!=curr) //BUG: pred.right!=curr bhi nhi hona chahiye warna woh jata rahega
                        pred=pred.right;
           
                    if(pred.right==null){ // link
                        pred.right=curr;
                        curr=curr.left;
                    }
                    else{  //unlink -- if pred.right==curr
                        pred.right=null;
                        ans.add(curr.val);
                        curr=curr.right;
                    }
                }
                else{
                    ans.add(curr.val);
                    curr=curr.right;
                }
            }
            return ans;
        }
}
