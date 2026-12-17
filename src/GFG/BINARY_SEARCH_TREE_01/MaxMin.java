package GFG.BINARY_SEARCH_TREE_01;

public class MaxMin {  //in a binary tree
    public static int max(Node root){
        if(root==null) return Integer.MIN_VALUE;
        int leftMax= max(root.left);
        int rightMax= max(root.right);
        return Math.max(root.val,Math.max(leftMax,rightMax));
    }
    public static int min(Node root){
        if(root==null) return Integer.MAX_VALUE;
        int leftMin= min(root.left);
        int rightMin= min(root.right);
        return Math.min(root.val,Math.min(leftMin,rightMin));
    }
}
