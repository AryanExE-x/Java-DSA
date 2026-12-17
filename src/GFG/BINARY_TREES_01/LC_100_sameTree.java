package GFG.BINARY_TREES_01;

public class LC_100_sameTree {
    public boolean isSameTree(Node p, Node q) {
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val!=q.val) return false;

        if(!isSameTree(p.left,q.left)) return false;
        if(!isSameTree(p.right,q.right)) return false;
        return true;
        //or DO THIS
        //return ((isSameTree(p.left,q.left)) && (isSameTree(p.right,q.right))); //true only when both are true
    }
}
 
 // 1. Handle empty nodes
// if (baseCase) return result;

 // 2. Process the current node
// if (currentNodeConditionFails) return false;

 // 3. Recursively process the children
// return leftSubtreeResult && rightSubtreeResult;