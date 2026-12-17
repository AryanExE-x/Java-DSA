package GFG.BINARY_SEARCH_TREE_01;

public class LC_938_rangeSumBST {
    public int rangeSumBST(TreeNode root, int low, int high) {
        if(root==null) return 0;
        if(root.val<low) return rangeSumBST(root.right,low,high); //go right
        else if(root.val>high) return rangeSumBST(root.left,low,high);  //go left
        else{ //lies in range
            return root.val + rangeSumBST(root.left,low,high) + rangeSumBST(root.right,low,high);
        }
    }
}
