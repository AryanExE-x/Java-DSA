package GFG.BINARY_SEARCH_TREE_02;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
class Triplet{
    int max;
    int min;
    boolean isBST;
    Triplet(int max, int min, boolean isBSt){
        this.max=max;
        this.min=min;
        this.isBST=isBSt;
    }
}
public class ValidateBST_MaxMinTRIPLET {

    //to check whether a Binary Tree is a BST or not
    
    boolean solutionIsBST(Node root){
        return maxMin(root).isBST;
    }

    Triplet maxMin(Node root){
        if(root==null) return new Triplet(Integer.MIN_VALUE,Integer.MAX_VALUE,true);
        Triplet lst = maxMin(root.left);
        Triplet rst = maxMin(root.right);
        int maxVal = Math.max(root.val,Math.max(lst.max,rst.max)); //check constructor
        int minVal = Math.min(root.val,Math.min(lst.min,rst.min));
        boolean isBST = lst.isBST && rst.isBST && (lst.max<root.val) && (rst.min>root.val);
        
        //root ke left ki saari values root se choti honi chahiye and  lst.max<root.val
        //root ke right ki saari values root se badi honi chahiye rst.min>root.val tabhi valid BST hoga

        return new Triplet(maxVal,minVal,isBST);
    }
}
