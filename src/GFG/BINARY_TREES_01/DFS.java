package GFG.BINARY_TREES_01;

public class DFS { //Depth First Search

    public static void preorder(Node root){ //preorder
        if(root==null) return;
        System.out.print(root.val + " ");
        preorder(root.left); //left ki saari values print krdega
        preorder(root.right); //right ki saari values print krdega
    }
    public static void inorder(Node root){ //preorder
        if(root==null) return;
        inorder(root.left); //left ki saari values print krdega
        System.out.print(root.val + " ");
        inorder(root.right); //right ki saari values print krdega
    }
    public static void postorder(Node root){ //preorder
        if(root==null) return;
        postorder(root.left); //left ki saari values print krdega
        postorder(root.right); //right ki saari values print krdega
        System.out.print(root.val + " ");
    }
    public static void main(String[] args) {
        //          3
        //        /   \
        //       4     2
        //      / \   / \
        //    -1   1 6   9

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
        preorder(a);
        System.out.println();
        inorder(a);
        System.out.println();
        postorder(a);
        
    }
}
