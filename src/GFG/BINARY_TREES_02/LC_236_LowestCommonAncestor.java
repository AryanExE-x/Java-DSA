package GFG.BINARY_TREES_02;

public class LC_236_LowestCommonAncestor { //DO AGAIN
        //GFG QUESTION APPROACH
        public Node lca(Node root, int p, int q) { //TC-  O(n)
            if(root==null) return null;
            if(root.val==p || root.val==q) return root;
            boolean pLiesInLeft = exists(root.left,p);
            boolean qLiesInRight = exists(root.right,q);
            if(pLiesInLeft && !qLiesInRight) return lca(root.left,p,q); //both lie in left
            else if(!pLiesInLeft && qLiesInRight) return lca(root.right, p, q); //both lie in right
            else{ 
                //(pLiesInLeft && qLiesInRight) return root
                //(!pLiesInLeft && !qLiesInRight) return root
                return root;
            }
        }
        public boolean exists(Node root, int val){
            if(root==null) return false;
            if(root.val==val) return true;
            return exists(root.left,val) || exists(root.right,val);
        }

        //OPTIMIZE: SHORTER SOLUTION
        public Node LCA(Node root, int p , int q){
            if(root==null) return null;
            if(root.val==p || root.val==q) return root;
            Node l = LCA(root.left,p,q);
            Node r = LCA(root.right,p,q);
            if(l!=null && r!=null) return root;
            return (l==null) ? r : l;
        }


}

