package GFG.BINARY_SEARCH_TREE_01;

public class LC_701_insertInBST {  
        void attach(Node root, int key){
            if(root==null) return;
            if(root.val==key) return; //kuch attach hi nhi hoga fir toh. since its a BST

            if(root.val<key) {
                if(root.right==null){ //agar uska right wala khali mile whi attach krdo
                    Node t = new Node(key);
                    root.right=t;
                } //otherwise uske right mein jaate raho
                else attach(root.right,key); //MOVE TO RIGHT
            }  

            else if(root.val>key) {
                if(root.left==null){ //agar uska left wala khali mile whi attach krdo
                    Node t = new Node(key);
                    root.left=t;
                } //otherwise uske left mein dekho ab jate jate recursively
                else attach(root.left,key); //MOVE TO LEFT
            }
        }

        public Node insertIntoBST(Node root, int key) {
            if(root==null) return new Node(key); //base case in case of an empty BST. just add a new Node with key value
            attach(root,key);
            return root;
        }
        //OPTIMIZE: RECURSIVE METHOD
        
        public TreeNode insertIntoBST(TreeNode root, int val) {  //jaha null miljaye with satisying left and right conditions
            if (root == null) {
                return new TreeNode(val);  //daaldo idhar hi
            }

            if(root.val==val) return root; //same cant be there in bst. all distinct

            if (val < root.val) {
                root.left = insertIntoBST(root.left, val);  //search in left
            } 
            else {
                root.right = insertIntoBST(root.right, val);  //search in right
            }

            return root;
        }


}
