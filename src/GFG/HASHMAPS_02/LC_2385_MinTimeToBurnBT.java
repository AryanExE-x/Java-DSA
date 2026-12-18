package GFG.HASHMAPS_02;
//!HARD LEETCODE QUESTION
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left;
    Node right;
}
class Pair{
    Node node;
    int time=0;
    Pair(Node node, int time){
        this.node=node;
        this.time=time;
    }
}
public class LC_2385_MinTimeToBurnBT {
    //ek parent hashmap
    //ek burned hashet
    //ek queue for dfs
    //start kro queue mein add krke
    //nikaalo, then left right and parent ko burn kro
    //add kro burnt hashset mein
    //similarly keep on repeating, front ko dequeue kro uske left right aur parent ko burn kro and check if they are already burnt
    //if not then burned hashset mein daalo aur similarly queue dequeue krte raho

    static Node start;
    static HashMap<Node,Node> parent;  //<current root, parent>
    public static int minTime(Node root, int target){
        start=null;
        parent=new HashMap<>();
        dfs(root,target);
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(start, 0));
        HashSet<Node> burnt = new HashSet<>();
        burnt.add(start);
        int finalTime=0;
        while(q.size()>0){  //or !q.isEmpty()
            Pair front = q.remove();
            int dist = front.time;
            finalTime=Math.max(finalTime, dist); //important***
            Node node = front.node;
            if(node.left!=null && !burnt.contains(node.left)){  //for left child
                q.add(new Pair(node.left, dist+1));
                burnt.add(node.left);
            }
            if(node.right!=null && !burnt.contains(node.right)){  //for right child
                q.add(new Pair(node.right,dist+1));
                burnt.add(node.right);
            }
            if(parent.containsKey(node) && !burnt.contains(parent.get(node))){ //for parent, we check its value <node,parent> and if its burnt or not
                q.add(new Pair(parent.get(node),dist+1)); //if not burnt then do the same for parent as we did for children
                burnt.add(parent.get(node));
            }

        }
        return finalTime;
    }
    private static void dfs(Node root,int target){
        if(root==null) return;
        if(root.data==target) start=root;
        if(root.left!=null) parent.put(root.left, root);
        if(root.right!=null) parent.put(root.right, root);
        dfs(root.left,target);
        dfs(root.right,target);
    }
}
