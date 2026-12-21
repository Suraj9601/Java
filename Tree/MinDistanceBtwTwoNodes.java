// GFG : Min Distance Between Two in Binary Tree
/* A binary tree node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = null;
        right = null;
    }
}
*/

class Solution {
    
    public Node lca(Node root, int a, int b) {
        if(root == null || root.data == a || root.data == b) {
            return root;
        }
        Node leftLca = lca(root.left, a, b);
        Node rightLca = lca(root.right, a, b);
        
        if(leftLca == null) {
            return rightLca;
        }
        if(rightLca == null) {
            return leftLca;
        }
        return root;
    }
    
    public int getDist(Node root, int n) {
        if(root == null) {
            return -1;
        }
        if(root.data == n) {
            return 0;
        }
        int leftDist = getDist(root.left, n);
        int rightDist = getDist(root.right, n);
        
        if(leftDist == -1 && rightDist == -1 ) {
            return -1;
        } else if(leftDist == -1) {
            return rightDist + 1;
        } else {
            return leftDist + 1;
        }
        
    }
    public int findDist(Node root, int a, int b) {
        // code here
        Node lca = lca(root, a, b);
        int d1 = getDist(lca,a);
        int d2 = getDist(lca,b);
        
        return d1 + d2;
    }
}