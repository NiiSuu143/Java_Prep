public class BinaryBasic {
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
        static int idx = -1;
        // Preorder building tree => O(n)
        public Node buildTree(int[] nodes) {
            idx++;
            if(nodes[idx] == -1) {
                return null;
            }

            Node newNode = new Node(nodes[idx]);
            newNode.left = buildTree(nodes);
            newNode.right = buildTree(nodes);

            return newNode;
        }

        // Preorder print
        public void preorder(Node root) {
            // base case
            if(root == null) {
                System.out.print(-1+" ");
                return ;
            }
            System.out.print(root.data+" ");
            preorder(root.left);
            preorder(root.right);
        }

        // Inorder
        public void inorger(Node root) {
            // base case
            if(root == null) {
                return ;
            }
            inorger(root.left);
            System.out.print(root.data+" ");
            inorger(root.right);
        }
    }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);
        System.out.println("Root : "+root.data);

        tree.preorder(root);
        System.out.println();
        tree.inorger(root);;
    }
}
