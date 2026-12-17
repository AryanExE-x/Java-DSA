package GFG.BINARY_SEARCH_TREE_01;

import java.util.ArrayList;

public class LC_230_kth_smallest_number { //OPTIMIZE: "INORDER TRAVERSAL"
    //find INORDER OF BST and store it in array. therefore the array will be sorted
    //find arr[k-1] for kth smallest number

    //TC O(n)
    //SPACE O(n).  dfs-> Auxiliary space-> O(levels)

    public void inorder(Node root, ArrayList<Integer> arr){
        if(root==null) return;
        inorder(root.left,arr);
        arr.add(root.val);
        inorder(root.right,arr);
    }

    public int KthSmallestNode(Node root,int k){
        ArrayList<Integer> arr = new ArrayList<>();
        inorder(root, arr);
        return arr.get(k-1);

    }

}
