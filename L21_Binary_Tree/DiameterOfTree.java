public class DiameterOfTree {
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
            // recursion
            int leftHeight = height(root.left);
            int rightHeight = height(root.right);
            return Math.max(leftHeight, rightHeight) + 1;
        }

        // Diameter of the tree => O(n^2)
        public int diameter(Node root) {
            // base case 
            if(root == null) {
                return 0;
            }
            int leftDiameter = diameter(root.left);
            int leftHt = height(root.left);
            int rightDiameter = diameter(root.right);
            int rightHt = height(root.right);
            
            int seftDiameter = leftHt + rightHt + 1;

            int Diameter = Math.max(leftDiameter, Math.max(seftDiameter, rightDiameter));
            return Diameter;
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

        System.out.println("Diameter = "+tree.diameter(root));
    }
}
