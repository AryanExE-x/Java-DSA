package GFG.BINARY_TREES_01;
class TreeNode{
    int val;
    TreeNode left;
    TreeNode right;
    TreeNode(int val){
        this.val=val;
    }
}
public class LC_101_SymmetricTree {
    public boolean isSymmetric(TreeNode root) {
        Mirror(root.left);
        return isIdentical(root.left,root.right);
    }
    public boolean isIdentical(TreeNode p,TreeNode q){
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val!=q.val) return false;
        return (isIdentical(p.left,q.left) && isIdentical(p.right,q.right));
    }
    public TreeNode Mirror(TreeNode root){
        if(root==null) return null;
        TreeNode temp = root.left;
        root.left=root.right;
        root.right=temp;
        Mirror(root.left);
        Mirror(root.right);
        return root;
    }
}
