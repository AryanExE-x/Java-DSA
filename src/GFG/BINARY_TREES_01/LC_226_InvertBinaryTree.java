package GFG.BINARY_TREES_01;

public class LC_226_InvertBinaryTree {  //mirror image
    public Node invertTreePREORDER(Node root) {
        if(root==null) return null;
        Node temp = root.left;  //swapping
        root.left=root.right;
        root.right=temp;
        invertTreePREORDER(root.left);  //magic... recursively swap all the nodes
        invertTreePREORDER(root.right); //magic... recursively swap all the nodes using "PREORDER" (kaam,lst,rst) sub trees
        return root;
    }
    public Node invertTreeINORDER(Node root) {
        if(root==null) return null;
        invertTreeINORDER(root.left);  //magic... recursively swap all the nodes
        Node temp = root.left;  //swapping
        root.left=root.right;
        root.right=temp;
        invertTreeINORDER(root.left); //magic... recursively swap all the nodes using "INORDER" (lst,kaam i.e swapping,rst)
        return root;
    }
}
