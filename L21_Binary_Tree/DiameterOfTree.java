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

        // Approach 1 : Diameter of the tree => O(n^2)
        public int diameter2(Node root) {
            // base case 
            if(root == null) {
                return 0;
            }
            int leftDiameter = diameter2(root.left);
            int leftHt = height(root.left);
            int rightDiameter = diameter2(root.right);
            int rightHt = height(root.right);
            int seftDiameter = leftHt + rightHt + 1;
            int Diameter = Math.max(leftDiameter, Math.max(seftDiameter, rightDiameter));
            return Diameter;
        }

        // Approach 2 : Diameter of the tree => O(n)
        static class Info {
            int diam;
            int ht;
            public Info(int diam, int ht) {
                this.diam = diam;
                this.ht = ht;
            }
        }

        // Time complexity => O(n)
        public Info diameter(Node root) {
            // base case 
            if(root == null) {
                return new Info(0, 0);
            }
            Info leftInfo = diameter(root.left);
            Info rightInfo = diameter(root.right);

            int diam = Math.max(Math.max(leftInfo.diam, rightInfo.diam), leftInfo.ht + rightInfo.ht + 1);
            int ht = Math.max(leftInfo.ht, rightInfo.ht) + 1;

            return new Info(diam, ht);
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

        // System.out.println("Diameter = "+tree.diameter2(root));

        // tree.diameter(root) will return an object this time
        System.out.println("Diameter = "+tree.diameter(root).diam);
    }
}
