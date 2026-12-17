package GFG.BINARY_TREES_02;

public class LC_114_flattenBTtoLL {
    public static void flatten(Node root){
        if(root==null) return;
        Node lst = root.left;
        Node rst = root.right;
        //store lst and rst first

        root.left=null;
        root.right=null; 
        //detached

        //now flatten
        flatten(lst);
        flatten(rst);
        root.right=lst; //root ke right mein lst ko attach kro
        Node lstLastEl = root; //ye lst ka last element hoga after flattened out
        while(lstLastEl.right!=null) //traverse till the end of the flattened list
            lstLastEl=lstLastEl.right;  //last element of flattened list
        lstLastEl.right=rst; //Attach the right subtree to the right of the root. root ke right pe rst ko attach kro
    }
}
//- Time complexity: \(O(n^2)\) in the worst case. 
// The loop searches for the end of the flattened left subtree at each node. 
// For a highly skewed tree, these repeated scans can add up to quadratic time.

// - Auxiliary space: \(O(h)\) for recursive calls, where \(h\) is the tree height. 
// In the worst case, this is \(O(n)\).
