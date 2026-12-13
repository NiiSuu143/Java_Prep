import java.util.ArrayList;

public class RootToLeaf_Path {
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

    public static Node buildTree(Node root, int val) {
        if(root == null) {
            root = new Node(val);
            return root;
        }

        if(root.data > val) {
            root.left = buildTree(root.left, val);
        } else {
            root.right = buildTree(root.right, val);
        }
        return root;
    }

    // inorder
    public static void inorder(Node root) {
        // base case 
        if(root == null) {
            return ;
        }

        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }

    // print path
    public static void printPath(ArrayList<Integer> path) {
        for(int i=0; i<path.size(); i++) {
            System.out.print(path.get(i)+" -> ");
        }
        System.out.println("null");
    }

    // Root to leaf Paths
    public static void printRoot2Leaf(Node root, ArrayList<Integer> path) {
        // base case 
        if(root == null) {
            return ;
        }

        // add(Node) to path
        path.add(root.data);

        // when we reach leaf
        if(root.left == null && root.right == null) {
            printPath(path);
        }
        
        // left subtree
        printRoot2Leaf(root.left, path);
        // right subtree
        printRoot2Leaf(root.right, path);

        path.remove(path.size()-1);
        return ;
    }
    public static void main(String[] args) {
        int values[] = {8, 5, 3, 6, 10, 11, 14};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = buildTree(root, values[i]);
        }
        inorder(root);
        System.out.println();
        
        ArrayList<Integer> path = new ArrayList<>();
        printRoot2Leaf(root, path);
    }
}
