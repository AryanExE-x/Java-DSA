package GFG.BINARY_SEARCH_TREE_01;

public class GFG_countNodesinRange {
    //include lowRange and highRange
    //Count nodes in the range

    int getCount(Node root, int l, int h){
        if(root==null) return 0;
        if(root.val<l) return getCount(root.right, l, h); //value less than l, then go right
        else if(root.val>h) return getCount(root.left, l, h); //value greater than h, then go left
        else{  //values lies in the range val>=l and val<=h
            return 1 + getCount(root.left, l, h) + getCount(root.right, l, h);
        }
    }
}
