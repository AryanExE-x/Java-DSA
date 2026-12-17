package GFG.BINARY_TREES_01;

import java.util.LinkedList;
import java.util.Queue;

class Pair{
    Node node;
    int level;
    Pair(Node node,int level){
        this.node=node;
        this.level=level;
    }
}

public class LeveLOrderTraversal_BFS { //Breadth first search (QUEUES)
    
    public static int levels(Node root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));
    }
    //print all nodes at a particular level using DFS.
    public static void kthLlevel(Node root, int level, int k){ //TC--too much. alot of redundant tasks
        if(root==null) return;
        if(level==k) System.out.print(root.val + " ");
        kthLlevel(root.left, level+1, k);
        kthLlevel(root.right, level+1, k);
    }

    public static void levelOrderLineWise(Node root) {  //print each level on a separate line using a queue and a Pair class
        Queue<Pair> q = new LinkedList<>();
        int currLvl=0;
        q.add(new Pair(root,0));
        while(!q.isEmpty()){
            Pair front = q.remove();
            if(front.level!=currLvl){ //important
                currLvl++;
                System.out.println();
            }
            System.out.print(front.node.val + " ");
            if(front.node.left!=null) q.add(new Pair(front.node.left,currLvl));
            if(front.node.right!=null) q.add(new Pair(front.node.right,currLvl));
        }
        System.out.println();        
    }
    public static void levelOrderLineWiseCorrected(Node root) {
    if (root == null) return;

    Queue<Pair> q = new LinkedList<>();
    int currLvl = 0;

    q.add(new Pair(root, 0));

    while (!q.isEmpty()) {
        Pair front = q.remove();

        if (front.level != currLvl) {
            currLvl = front.level;
            System.out.println();
        }

        System.out.print(front.node.val + " ");

        if (front.node.left != null) {
            q.add(new Pair(front.node.left, front.level + 1));
        }

        if (front.node.right != null) {
            q.add(new Pair(front.node.right, front.level + 1));
        }
    }

    System.out.println();
}
    //root ko queue mein daalo
    //queue ke front ko bahar nikaalo print kro
    //aur uske bacchon ko queue mein push kro
    //repeat until its done
    public static void levelOrder(Node root){  //print all nodes level by level using a queue.
        Queue<Node> q = new LinkedList<>();
        if(root == null) return;
        q.add(root);
        while(!q.isEmpty()){ //q.size()>0
            Node front = q.remove();
            System.out.print(front.val + " ");
            if(front.left!=null) q.add(front.left);
            if(front.right!=null) q.add(front.right);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        //          3
        //        /   \
        //       4     2
        //      / \    / \
        //    -1   1  6   9

        Node a = new Node(3);
        Node b = new Node(4);
        Node c = new Node(2);
        Node d = new Node(-1);
        Node e = new Node(1);
        Node f = new Node(6);
        Node g = new Node(9);
        a.left=b; a.right=c;
        b.left=d; b.right=e;
        c.left=f; c.right=g;
        levelOrder(a);
        System.out.println();
        System.out.println("-------");
        levelOrderLineWise(a);
        System.out.println();
        kthLlevel(a, 0, 2);
        System.out.println("\n");

//printing by each level

        for(int i=0;i<levels(a);i++){ //O(n^2)
            kthLlevel(a, 0, i);
            System.out.println();
        }
    }
}
