package GFG.BINARY_SEARCH_TREE_01;
import java.util.*;
public class LC_538_bst_to_gst {
    //SUFFIX SUM
    //1 3 7 12 45 --> 68 67 64 57 45   ye tree mein krna hai

    //PREFIX SUM
    //1 3 7 12 45 --> 1 4 11 23 68

    public Node transformToBST(Node root){
        ArrayList<Node> arr = new ArrayList<>();
        revinorder(root,arr); //  45 12 7 3 1
        // Collections.reverse(arr); // we dont need it since we are using reverse inorder now

        int sum=0;
        for(int i=0;i<arr.size();i++){
            int val=arr.get(i).val;  //store value of element initially
            arr.get(i).val=sum+val;  //re-assign the value of element with sum of previous elements+the original element
            sum+=val;  //keep updating sum
        }
        return root;
    }
    public void revinorder(Node root,ArrayList<Node> arr){ //this is to obtain the nodes of BST in a sorted order and store in an arraylist
        if(root==null) return;
        revinorder(root.right,arr);
        arr.add(root); //we have arraylist of return type node, so add nodes in the arraylist instead of their values
        revinorder(root.left,arr);
    }


}
