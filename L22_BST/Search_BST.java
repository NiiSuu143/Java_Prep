public class Search_BST {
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

    public static void inOrder(Node root) {
        // base case
        if(root == null) {
            return ;
        }

        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    public static boolean searchNode(Node root, int key) {
        // base case
        if(root == null) {
            return false;
        }

        if(root.data == key) {
            return true;
        }

        if(root.data > key) {
            return searchNode(root.left, key);
        } else {
            return searchNode(root.right, key);
        }

    }
    public static void main(String[] args) {
        int values[] = {5, 1, 3, 4, 2, 7};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = buildBST(root, values[i]);
        }
        inOrder(root);
        System.out.println();

        int key = 10;
        if(searchNode(root, key)) {
            System.out.println("Node is found");
        } else {
            System.out.println("Node is not found");
        }
    }
}
