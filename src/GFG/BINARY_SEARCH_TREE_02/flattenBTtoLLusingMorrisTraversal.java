package GFG.BINARY_SEARCH_TREE_02;

public class flattenBTtoLLusingMorrisTraversal {
    public static void flattenTree(Node root){
        Node curr = root;
        while(curr!=null){
            if(curr.left!=null){
                //find pred
                 Node pred = curr.left;
                 while(pred.right!=null) pred = pred.right;

                 pred.right=curr.right;
                 curr.right=curr.left;
                 curr.left=null;
                 curr=curr.right;
            }
            else curr=curr.right; 
        }

    }
}
