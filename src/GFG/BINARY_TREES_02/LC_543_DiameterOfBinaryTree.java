package GFG.BINARY_TREES_02;

//"DYNAMIC PROGRAMMING OF TREES"

public class LC_543_DiameterOfBinaryTree { //diamter may or may not pass from the root node
    static int max;
    public int diameter(Node root){
        max = 0;
        levels(root);
        return max;
    }   
    public int levels(Node root){
        if(root==null) return 0;
        int leftLevels=levels(root.left);
        int rightLevels=levels(root.right);
        int dia = leftLevels+rightLevels; //EXTRA LINES FOR THIS CODE
        max = Math.max(max, dia); //EXTRA LINES FOR THIS CODE
        return 1+Math.max(leftLevels, rightLevels);
    } 
}
