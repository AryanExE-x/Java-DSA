package GFG.BINARY_TREES_01;
class Node{
    int val;
    Node left;
    Node right;
    Node(int val){
        this.val=val;
    }
}
public class Implementation {
    public static void display(Node root){ //preorder
        if(root==null) return;
        System.out.print(root.val + " ");
        display(root.left); //left ki saari values print krdega
        display(root.right); //right ki saari values print krdega
    }
    //TODO: root.val , (LST , RST)

    public static int size(Node root){
        if(root==null) return 0;
        if(root.left==null && root.right==null) return 1; // OPTIMIZE: THIS IF FOR "LEAF NODE". ALTHOUGH NOT REQUIRED
        return 1 + size(root.left)+size(root.right);
    }

    public static int sumOfValues(Node root){
        if(root==null) return 0;
        return root.val + sumOfValues(root.left)+ sumOfValues(root.right);
    }

    public static int productOfValues(Node root){
        if(root==null) return 1;
        return root.val * productOfValues(root.left) * productOfValues(root.right);
    }

    public static int maximumValue(Node root){
        if(root==null) return Integer.MIN_VALUE;
        return Math.max(root.val,Math.max(maximumValue(root.left),maximumValue(root.right)));
    }

    public static int minimumvalue(Node root){
        if(root==null) return Integer.MAX_VALUE;
        return Math.min(root.val,Math.min(minimumvalue(root.left),minimumvalue(root.right)));
    }

    public static int levels(Node root){
        if(root==null) return 0;
        return 1 + Math.max(levels(root.left),levels(root.right));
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
        display(a);
        System.out.println();
        System.out.println("Size " + size(a));
        System.out.println();
        System.out.println("Sum " + sumOfValues(a));
        System.out.println("Product " + productOfValues(a));
        System.out.println();
        System.out.println("Max value " + maximumValue(a));
        System.out.println("Min value " + minimumvalue(a));
        System.out.println();
        System.out.println("Levels " +levels(a));
    }
}
