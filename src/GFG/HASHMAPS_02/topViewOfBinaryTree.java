package GFG.HASHMAPS_02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Queue;

class Node{
    int data;
    Node left;
    Node right;
}

class Pair{
    Node node;
    int dist;
    Pair(Node node,int dist){
        this.node=node;
        this.dist=dist;
    }
}

public class topViewOfBinaryTree {
    // BFS lagao 

    static ArrayList<Integer> topView(Node root){
        ArrayList<Integer> ans = new ArrayList<>();
        HashMap<Integer,Integer> map = new HashMap<>(); //<horizontal dist,node data>
        Queue<Pair> q = new LinkedList<>();
        Pair p = new Pair(root, 0);
        q.add(p);
        int minDist=Integer.MAX_VALUE;
        int maxDist=Integer.MIN_VALUE;
        while(q.size()>0){
            Pair front = q.remove();
            Node node = front.node;
            int dist = front.dist;
            minDist=Math.min(dist, minDist);
            maxDist=Math.max(dist, maxDist);
            if(!map.containsKey(dist)) map.put(dist, node.data); //work
            if(node.left!=null) q.add(new Pair(node.left,dist-1));
            if(node.right!=null) q.add(new Pair(node.right,dist+1));

        }
        for(int i=minDist;i<=maxDist;i++){
            ans.add(map.get(i));
        }
        return ans;
    }
}
