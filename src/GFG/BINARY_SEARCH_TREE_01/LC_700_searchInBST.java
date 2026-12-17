package GFG.BINARY_SEARCH_TREE_01;

public class LC_700_searchInBST {
    public TreeNode searchBST(TreeNode root, int val) {
        if(root==null) return null;
        if(root.val==val) return root;
        else if(root.val>val) return searchBST(root.left,val);
        else return searchBST(root.right,val);
    }
}
//TC
//best case O(logn)  perfect bst
//worst case O(n)  degenerate . single lined