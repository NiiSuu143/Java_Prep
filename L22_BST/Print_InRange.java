public class Print_InRange {
    static class Node {
        int data;
        Node left;
        Node right;
        public Node(int data) {
            this.data = data;
            this.left = null;
            this.right = null;
        }
    }

    // build node 
    public static Node buildBST(Node root, int val) {
        if(root == null) {
            root = new Node(val);
            return root;
        }

        if(root.data > val) {
            // left subtree
            root.left = buildBST(root.left, val);
        } else {
            // right subtree
            root.right = buildBST(root.right, val);
        }
        return root;
    }

    // inorder
    public static void inOrder(Node root) {
        // base case
        if(root == null) {
            return ;
        }

        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    // print in range
    public static void printInRange(Node root, int k1, int k2) {
        if(root == null) {
            return ;
        }

        if(root.data >= k1 && root.data < k2) {
            printInRange(root.left, k1, k2);
            System.out.print(root.data+" ");
            printInRange(root.right, k1, k2);
        } else if(root.data < k1) {
            printInRange(root.right, k1, k2);
        } else {
            printInRange(root.left, k1, k2);
        }
    }
    public static void main(String[] args) {
        int values[] = {8, 5, 3, 6, 1, 4, 10, 14, 11};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = buildBST(root, values[i]);
        }
        inOrder(root);
        System.out.println();

        printInRange(root, 5, 12);
    }
}
