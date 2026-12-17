package GFG.BINARY_TREES_01;

import java.util.ArrayList;
import java.util.*;

public class rough {
    public boolean pathSum(Node root, int target){
        if(root==null) return false;
        if(root.left==null && root.right==null){
            if(root.val==target) return true;
            else return false;
        }
        return pathSum(root.left, target-root.val) || pathSum(root.right, target-root.val);
    }
    public boolean symmetric(Node root){
        if(root==null) return false;
        mirror(root.left);
        return isIdentical(root.left, root.right);
    }
    public boolean isIdentical(Node p,Node q){
        if(p==null && q==null) return true;
        if(p==null || q==null) return false;
        if(p.val!=q.val) return false;
        return isIdentical(p.left, q.left) && isIdentical(p.right, q.right)
    }
    public void mirror(Node root){
        if(root==null) return;
        Node temp = root.left;
        root.left=root.right;
        root.right=temp;
        mirror(root.left);
        mirror(root.right);
    }
    public ArrayList<ArrayList<Integer>> levelOrder (Node root){
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        while(q.size()>0){
            ArrayList<Integer> level = new ArrayList<>();
            int size= q.size();
            for(int i=0;i<size;i++){
                Node node = q.remove();
                level.add(node.val);

                if(node.left!=null) q.add(node.left);
                if(node.left!=null) q.add(node.right);
            }
            ans.add(level);
        }
        return ans;
    } 
}
