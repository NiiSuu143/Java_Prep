import java.util.LinkedList;
import java.util.Queue;

public class Kth_Level {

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

    // Time complexity => O(n)
    public static void kLevel_Iteration(Node root, int k) {
        Queue<Node> q = new LinkedList<>();
        q.add(root);
        q.add(null);
        int level = 1;

        while(!q.isEmpty()) {
            Node currNode = q.remove();
            if(currNode == null) {
                if(level == k) {
                    System.out.println();
                    return ;    // done with level k, no need to traverse deeper
                }
                level++;

                if(q.isEmpty()) {
                    break;
                } else {
                    q.add(null);
                }
            } else {
                // checking level == k
                if(level == k) {
                    System.out.print(currNode.data+" ");
                }

                if(currNode.left != null) {
                    q.add(currNode.left);
                }

                if(currNode.right != null) {
                    q.add(currNode.right);
                }
            }
        }
    }

    // Time complexity => O(n)
    public static void kLevel(Node root, int level, int k) {
        // base case
        if(root == null) {
            return ;
        }

        // if level == k then print that Node and we can return
        if(level == k) {
            System.out.print(root.data+" ");
            return ;
        }
        // then go to left node
        kLevel(root.left, level+1, k);
        // then go to right node
        kLevel(root.right, level+1, k);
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

        int k = 3;
        System.out.println("Recursion one : ");
        kLevel(root, 1, k);
        System.out.println();

        System.out.println("Iteration one : ");
        kLevel_Iteration(root, k);
    }
}
