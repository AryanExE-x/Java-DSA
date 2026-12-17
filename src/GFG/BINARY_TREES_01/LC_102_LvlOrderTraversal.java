package GFG.BINARY_TREES_01;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class LC_102_LvlOrderTraversal {
    // public List<List<Integer>> levelOrder(TreeNode root) {
//     List<List<Integer>> ans = new ArrayList<>();
//     if(root == null) return ans;

//     Queue<TreeNode> q = new LinkedList<>();
//     q.add(root);

//     while(q.size() > 0) {
//         int size = q.size();
//         List<Integer> level = new ArrayList<>();

//         for(int i = 0; i < size; i++) {
//             TreeNode node = q.remove();
//             level.add(node.val);         OR           level.add(q.remove().val)

//             if(node.left != null) q.add(node.left);
//             if(node.right != null) q.add(node.right);
//         }

//         ans.add(level);
//     }

//     return ans;
// }
    public static List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> ans = new ArrayList<>();
        if(root==null) return ans;
        helper(root,ans);
        return ans;
    
    }
    public static void helper(TreeNode root, List<List<Integer>> ans){
        if(root==null) return;
        Queue<TreeNode> q = new LinkedList<>();
        q.add(root);
        while(q.size()>0){ //loop continues as the queue contains node. when empty-> every node has been processed
            int size=q.size(); //this determines current level
            List<Integer> level = new ArrayList<>();  //list for the current level  
            for(int i=0;i<size;i++){ //level = no of. times it will iterate
                TreeNode node = q.remove(); //q se nikaalo node mein dalo
                level.add(node.val); //add the value to the current list of level
                if(node.left!=null) q.add(node.left); //uske child ko daalo q mein if child exists
                if(node.right!=null) q.add(node.right); //uske child ko daalo q mein if child exists
            }
            ans.add(level);
        }
    }
    public static void main(String[] args) {
        TreeNode a = new TreeNode(10);
        TreeNode b = new TreeNode(20);
        TreeNode c = new TreeNode(30);
        TreeNode d = new TreeNode(40);
        TreeNode e = new TreeNode(50);
        TreeNode f = new TreeNode(60);
        TreeNode g = new TreeNode(70);
           //      10
           //     /  \
           //    20   30
           //   /  \    \
           //  40  50    70
           //        \
           //         60
        a.left=b; a.right=c;
        b.left=d; d.left=e;
        e.right=f;
        c.right=g;
        System.out.println(levelOrder(a));
        System.out.println("\n\n");
    }
}
