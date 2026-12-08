import java.util.*;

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

        // Preorder print => O(n)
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

        // Inorder => O(n)
        public void inorder(Node root) {
            // base case
            if(root == null) {
                return ;
            }
            inorder(root.left);
            System.out.print(root.data+" ");
            inorder(root.right);
        }

        // Postorder => O(n)
        public void postorder(Node root) {
            // base case 
            if(root == null) {
                return ;
            }
            postorder(root.left);
            postorder(root.right);
            System.out.print(root.data+" ");
        }

        // Level Order => O(n)
        public void levelorder(Node root) {
            if(root == null) {
                return ;
            }

            Queue<Node> q = new LinkedList<>();
            q.add(root);
            q.add(null);
            
            while(!q.isEmpty()) {
                Node currNode = q.remove();
                if(currNode == null) {
                    System.out.println();   // print nextLine
                    if(q.isEmpty()) {
                        break;
                    } else {
                        // add null again in the q for next level
                        q.add(null);
                    }
                } else {
                    System.out.print(currNode.data+" ");
                    if(currNode.left != null) {
                        q.add(currNode.left);
                    }
                    if(currNode.right != null) {
                        q.add(currNode.right);
                    }
                }
            }
        }
    }

    public static void main(String[] args) {
        int nodes[] = {1, 2, 4, -1, -1, 5, -1, -1, 3, -1, 6, -1, -1};
        BinaryTree tree = new BinaryTree();
        Node root = tree.buildTree(nodes);

        System.out.println("Root : "+root.data);

        System.out.println("Preorder : ");
        tree.preorder(root);
        System.out.println();

        System.out.println("Inorder : ");
        tree.inorder(root);
        System.out.println();

        System.out.println("Postorder : ");
        tree.postorder(root);
        System.out.println();

        System.out.println("Level Order : ");
        tree.levelorder(root);
        System.out.println();
    }
}
