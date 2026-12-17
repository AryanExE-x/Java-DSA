package GFG.BINARY_SEARCH_TREE_01;
import java.util.*;
public class LC_98_ValidateBST {
    public boolean isValidBST(TreeNode root) {
        ArrayList<Integer> ans = new ArrayList<>();
        inorder(root,ans);  //inorder will sort since its a BST and store in ans
        for(int i=1;i<ans.size();i++){  //check if sorted or not
            if(ans.get(i)<=ans.get(i-1)){
                return false;
            }
        }
        return true;
        }

    public void inorder(TreeNode root, ArrayList<Integer> ans){
        if(root==null) return;
        inorder(root.left,ans);
        ans.add(root.val);
        inorder(root.right,ans);
    }
}
