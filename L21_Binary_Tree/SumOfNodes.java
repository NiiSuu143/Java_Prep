public class SumOfNodes {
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
        public int sum(Node root) { // O(n)
            // base case 
            if(root == null) {
                return 0;
            }
            // recursion part
            int currValue = root.data;
            int leftSum = sum(root.left);
            int rightSum = sum(root.right);
            int total = leftSum + currValue + rightSum; // +currValue to add the currRoot data
            return total;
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
        System.out.println("Sum of Nodes = "+tree.sum(root));
    }
}
