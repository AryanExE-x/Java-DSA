package GFG.BINARY_SEARCH_TREE_02;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
class Pair{
    int max;
    int min;
    Pair(int max, int min){
        this.max=max;
        this.min=min;
    }
}
public class ValidateBST_MaxMinPair {

    //to check whether a Binary Tree is a BST or not
    
    static boolean flag;
    boolean isBST(Node root){
        flag=true;
        maxMin(root);
        return flag;
    }

    Pair maxMin(Node root){
        if(root==null) return new Pair(Integer.MIN_VALUE,Integer.MAX_VALUE);
        Pair lst = maxMin(root.left);
        Pair rst = maxMin(root.right);
        int maxVal = Math.max(root.val,Math.max(lst.max,rst.max)); //check constructor
        int minVal = Math.min(root.val,Math.min(lst.min,rst.min));
        if(lst.max >= root.val || rst.min <= root.val) flag = false;
        return new Pair(maxVal,minVal);
    }
}
