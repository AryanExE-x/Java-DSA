package GFG.BINARY_TREES_02;
import java.util.*;

public class GFG_PathFromRootWith_a_SUM {
    public static ArrayList<ArrayList<Integer>> printPaths(Node root, int sum){
        ArrayList<ArrayList<Integer>> ans = new ArrayList<>();
        ArrayList<Integer> arr = new ArrayList<>();
        dfs(root,arr,ans,sum);
        return ans;
    }
    public static void dfs(Node root, ArrayList<Integer> arr, ArrayList<ArrayList<Integer>> ans , int sum){
        arr.add(root.val);
        if(sum==root.val){
            ans.add(new ArrayList<>(arr));
        }
        if(root.left!=null) dfs(root.left,arr,ans,sum-root.val);
        if(root.right!=null) dfs(root.right,arr,ans,sum-root.val);
        arr.remove(arr.size()-1); //backtrack
    }
}
