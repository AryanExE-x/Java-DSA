package GFG.BINARY_SEARCH_TREE_02;
//!HARD LEETCODE QUESTION

class Quad{
    int max;
    int min;
    int size;
    boolean isBST;
    Quad(int max,int min,int size,boolean isBSt){
        this.max=max;
        this.min=min;
        this.size=size;
        this.isBST=isBSt;
    }
}

public class GFG_LC_LargestBST_Subtree { 
    //ek bst mein check krna hai kitne bst hai and return krni hai max size of that bst possible.
    static int maxSize;
    static int largestBSTsize(Node root){
        maxSize=0;
        helper(root);
        return maxSize;
    }

    static Quad helper(Node root){
        if(root==null) return new Quad(Integer.MIN_VALUE,Integer.MAX_VALUE,0,true);
        Quad lst = helper(root.left);
        Quad rst = helper(root.right);
        int maxVal = Math.max(root.val,Math.max(lst.max,rst.max)); //check constructor
        int minVal = Math.min(root.val,Math.min(lst.min,rst.min));

        int size = 1 + lst.size+rst.size;

        boolean isBST = lst.isBST && rst.isBST && (lst.max<root.val) && (rst.min>root.val);
        
        //root ke left ki saari values root se choti honi chahiye and  lst.max<root.val
        //root ke right ki saari values root se badi honi chahiye rst.min>root.val tabhi valid BST hoga

        if(isBST) maxSize = Math.max(size,maxSize);
        return new Quad(maxVal,minVal,size,isBST);
    }

}
