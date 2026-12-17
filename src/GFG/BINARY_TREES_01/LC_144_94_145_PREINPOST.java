package GFG.BINARY_TREES_01;
import java.util.ArrayList;
import java.util.List;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
public class LC_144_94_145_PREINPOST{
    public List<Integer> preorderTraversal(Node root) {
        List<Integer> ans = new ArrayList<>();
        helper(root,ans);
        return ans; 
    }
    public void helper(Node root, List<Integer> ans){
        if(root==null) return;
        ans.add(root.val);
        helper(root.left,ans);
        helper(root.right,ans);
    }
    public void helperInOrder(Node root, List<Integer> ans){
        if(root==null) return;
        helperInOrder(root.left,ans);
        ans.add(root.val);
        helperInOrder(root.right,ans);
    }
    //and so on....
}