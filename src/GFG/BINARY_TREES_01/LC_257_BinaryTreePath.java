package GFG.BINARY_TREES_01;

import java.util.ArrayList;
import java.util.List;

public class LC_257_BinaryTreePath {
    public static ArrayList<ArrayList<Integer>> binaryTreePaths(Node root) {
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>(); //ans stores every root-to-leaf path we discover.
        ArrayList<Integer> arr = new ArrayList<>(); //arr stores the path we are currently exploring.
        dfs(root,arr,ans);
        return ans;
    }
    public static void dfs(Node root, ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> ans){
        if(root==null) return;
        if(root.left==null && root.right==null){  //in case of leaf
            //if a leaf then, add the node to arr, copy the path into ans, remove the node from arr and return
            arr.add(root.val);
            ArrayList<Integer> list = new ArrayList<>(); //FOR EACH PATH, CREATE NEW LIST ("only triggers when a leaf is found")
            list.addAll(arr);
            //"Why make a copy?"
            // Because arr is reused and modified as DFS explores other branches. 
            // If you added arr directly to ans, later backtracking would change the same list object stored in your answers.
            // Creating a separate list preserves the completed path.
            //'IF WE DONT DO IT': this would store a reference to the same mutable list. 
            //So, When backtracking changes arr, the previously stored results would change too.
            ans.add(list);
            arr.remove(arr.size()-1); //backtracking ...We finish a complete path and remove the leaf before returning
            return;
        }
        arr.add(root.val); //not a leaf then add to arr and explore its left child and then right child
        dfs(root.left,arr,ans);
        dfs(root.right,arr,ans);
        arr.remove(arr.size()-1); //backtracking  ...
        // We finish exploring both children of a non-leaf node and remove that node before returning.
    }
// Time: \(O(n + L)\), where \(L\) is the total number of integers copied across all returned paths. Each node is visited once, and copying each root-to-leaf path takes time proportional to its length.
// Auxiliary space: \(O(h)\) for the current path and recursion stack, excluding the returned answer. The answer itself requires space for all the stored paths.
// Add the current node → explore the children → save a copy at each leaf → backtrack to restore the previous path.
//LEETCODE SOLUTION
    //!HARD LEETCODE QUESTION- BACKTRACKING
    class Solution {

    public List<String> binaryTreePaths(TreeNode root) {

        List<String> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();

        dfs(root, arr, ans);

        return ans;
    }

    public void dfs(TreeNode root, ArrayList<Integer> arr,
                    List<String> ans) {

        if(root == null)
            return;

        arr.add(root.val);

        if(root.left == null && root.right == null) {

            String path = "";

            for(int i = 0; i < arr.size(); i++) {

                path += arr.get(i);

                if(i != arr.size() - 1)
                    path += "->";
            }

            ans.add(path);

            arr.remove(arr.size() - 1);
            return;
        }

        dfs(root.left, arr, ans);
        dfs(root.right, arr, ans);

        // backtracking
        arr.remove(arr.size() - 1);
    }
}
}
