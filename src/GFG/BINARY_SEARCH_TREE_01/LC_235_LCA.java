package GFG.BINARY_SEARCH_TREE_01;

public class LC_235_LCA {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if(root==null) return null;
        if(root.val>p.val && root.val>q.val){ //bada hai root toh left mein search kro
            return lowestCommonAncestor(root.left,p,q);
        }
        else if(root.val<p.val && root.val<q.val){  //chota hai root toh right mein search kro
            return lowestCommonAncestor(root.right,p,q);
        }
        else return root; //milgya ancestor, it lies in between p and q
    }
}
