public class DiameterOfTree {
    static class Node {
        int data;
        Node left;
        Node right;

        Node(int data) {
            this.data = data;
        }
    }

    public static void preorder(Node root) {
        if (root == null) {
            return;
        }
        System.out.print(root.data + " ");
        preorder(root.left);
        preorder(root.right);
    }

    public static int height(Node root) {
        if(root == null) {
            return 0;
        }

        int lh = height(root.left);
        int rh = height(root.right);
        int h = Math.max(lh, rh) + 1;
        return h;
    }

    public static int diameterOfTree(Node root) {
        if(root == null) {
            return 0;
        }
        int ld = diameterOfTree(root.left);
        int rd = diameterOfTree(root.right);
        int lh = height(root.left);
        int rh = height(root.right);
    }

    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(7);
        preorder(root);
        System.out.println("\nHeight : "+height(root));
    }
}
