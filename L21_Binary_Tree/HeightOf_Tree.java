public class HeightOf_Tree {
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

    static class BinaryTree {
        public int height(Node root) {
            // base case
            if(root == null) {
                return 0;
            }
            // recursion part
            int lh = height(root.left);
            int rh = height(root.right);
            int height = Math.max(lh, rh) + 1;  // +1 to get curr height from current parent node to its leaf ie. it can be null
            return height;
        }
    }
    public static void main(String[] args) {
        /*******
                    1
                   / \
                  2   3
                 / \ / \
                4  5 6  7

         * *******/
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        BinaryTree tree = new BinaryTree();
        System.out.println("Height of tree = "+tree.height(root));
    }
}
