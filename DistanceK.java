class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        this.left = this.right = null;
    }
}

public class DistanceK {

    // Recursive function to print nodes at distance k
    public static void printNodesAtK(Node root, int k) {
        if (root == null) return;

        // If k becomes 0, print current node
        if (k == 0) {
            System.out.print(root.data + " ");
            return;
        }

        // Recur for left and right subtree
        printNodesAtK(root.left, k - 1);
        printNodesAtK(root.right, k - 1);
    }

    public static void main(String[] args) {
        /*
                 1
               /   \
              2     3
             / \   /
            4   5 6
        */

        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);

        int k = 2;
        printNodesAtK(root, k); // Output: 4 5 6
    }
}