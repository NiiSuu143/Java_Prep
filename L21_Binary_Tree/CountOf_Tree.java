public class CountOf_Tree {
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
        public int count(Node root) {   // time complexity => O(n)
            // base case
            if(root == null) {
                return 0;
            }

            // recursion
            int leftCount = count(root.left);
            int rightCount = count(root.right);
            int treeCount = leftCount + 1 + rightCount; // +1 is for count of currNode(currTree) itself
            return treeCount;
        }
    }
    public static void main(String[] args) {
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.right = new Node(6);

        BinaryTree tree = new BinaryTree();
        System.out.println("Count of Nodes = "+tree.count(root));
    }
}
