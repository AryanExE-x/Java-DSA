package GFG.BINARY_TREES_01;

public class LC_112_pathSum{ //we must only accept a matching sum when the path actually reaches a leaf.
      public boolean hasPathSum(Node root, int targetSum) { 
        if(root==null) return false; //no node
        if(root.left==null && root.right==null){ //finish the path at leaf. "check if current node is leaf node"
            if(targetSum==root.val) return true;
            else return false;
        }
        return hasPathSum(root.left,targetSum-root.val) || hasPathSum(root.right,targetSum-root.val); //any one can be true
    }//if either one of them is true, it returns true...
}
//if Node  is not a leaf
//move to the next node. subtract the value of the current node from the target since we dont need it anymore
///at leaf, Compare targetSum with root.val if They match, so return true.
