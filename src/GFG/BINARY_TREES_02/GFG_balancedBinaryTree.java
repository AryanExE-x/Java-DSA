package GFG.BINARY_TREES_02;

public class GFG_balancedBinaryTree { //levels(LST)==levels(RST) & should be valid for every node. difference can be 1. but should not exceed it
    // public int levels(Node root){
    //     if(root==null) return 0;
    //     return 1 + Math.max(levels(root.left),levels(root.right));
    // }
    // public boolean isBalanced(Node root){
    //     if(root==null) return true;
    //     int leftLevels = levels(root.left);
    //     int rightLevels = levels(root.right);
    //     if(Math.abs(leftLevels-rightLevels)>1) return false;
    //     return (isBalanced(root.left) && isBalanced(root.right));

    // } [BEKAAR RECURSION KE ANDAR RECURSION]
    
    static boolean flag;
    public boolean isBalanced(Node root){ //|leftlevels-rightlevels|<=1 this is the condition for a balanced binary tree
        if(root==null) return true;
        flag=true;
        levels(root);
        return flag;
    }
    public int levels(Node root){
        if(root==null) return 0;
        int leftLevels = levels(root.left);
        int rightLevels = levels(root.right);
        //A binary tree is height-balanced if, at every node, the heights of its left and right subtrees differ by at most 1.
        if(Math.abs(leftLevels-rightLevels)>1) flag=false;
        return 1 + Math.max(leftLevels,rightLevels);
    }
}
