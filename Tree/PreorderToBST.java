// GFG - Preorder to BST
/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class PreorderToBST {
    public Node preToBST(int pre[]) {
        // code here
        Node root = null;
        for(int i = 0; i < pre.length; i++) {
            root = insert(root, pre[i]);
        }
        return root;
    }
    
    public Node insert(Node root, int val) {
        if(root == null) {
            return new Node(val);
        }
        
        if(root.data > val) {
            root.left = insert(root.left, val);
        }
        
        if(root.data < val) {
            root.right = insert(root.right, val);
        }
        
        return root;
    }
}