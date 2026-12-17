package GFG.BINARY_TREES_02;
import java.util.*;
public class LC_199_rightViewBinaryTree {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        view(root,0,ans);  
        return ans;   
    }
    public void view(TreeNode root, int level, List<Integer> ans){
        if(root==null) return;
        if(level>=ans.size()) ans.add(root.val);
        else ans.set(level,root.val);
        view(root.left,level+1,ans);
        view(root.right,level+1,ans);
    }
}
