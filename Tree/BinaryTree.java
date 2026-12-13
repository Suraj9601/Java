
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
    }
}

public class BinaryTree {
    static int idx = -1;

    public Node buildTree(int[] nodes) {
        idx++;

        if (idx >= nodes.length || nodes[idx] == -1) {
            return null;
        }

        Node newNode = new Node(nodes[idx]);

        newNode.left = buildTree(nodes);
        newNode.right = buildTree(nodes);

        return newNode;
    }

    public static void main(String[] args) {
        int[] nodes = { 1, 2, 4, 5, -1, 4, 3, 2, 5, -1, -1 };

        BuildTree bt = new BuildTree();
        Node root = bt.buildTree(nodes);

        System.out.println(root.data);
    }
}
