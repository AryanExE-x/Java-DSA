package GFG.BINARY_SEARCH_TREE_01;
//balanced bst
//atmost 1 level ka diff in left and right for each node
//           4
//          / \
//         2   6
//        /\   /\
//       1  3 5  7
//                \
//                 8    this is a balanced bst


public class LC_108_SortedArrToBalancedBST {
    public Node sortedArrToBST(int[] arr){
        int n = arr.length;
        return convert(arr,0,n-1);
    }
    public Node convert(int[]arr, int lo, int hi){
        if(lo>hi) return null;
        int mid = (lo+hi)/2;
        Node root =  new Node(arr[mid]);
        root.left= convert(arr,lo,mid-1);
        root.right = convert(arr,mid+1,hi);
        return root;
    }
}
