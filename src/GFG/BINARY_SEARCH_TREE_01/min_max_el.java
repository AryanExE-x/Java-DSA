package GFG.BINARY_SEARCH_TREE_01;

public class min_max_el { //in case of bst
    public static int min(Node root){
        Node temp = root;
        while(temp.left!=null) temp=temp.left;
        return temp.val;
    }
    public static int max(Node root){
        Node temp = root;
        while(temp.right!=null) temp=temp.right;
        return temp.val;
    }
}
