import java.util.*;

public class LowestCommonAncestor {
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

    // time complexity -> O(n)
    public static boolean getPath(Node root, int n, ArrayList<Node> path) {
        // base case
        if(root == null) {
            return false;
        }

        // just add root to the path
        path.add(root);

        // check whether if we found n or not
        if(root.data == n) {
            return true;
        }

        // recursion part
        boolean foundLeft = getPath(root.left, n, path);
        boolean foundRight = getPath(root.right, n, path);

        // if either one of foundLeft or foundRight is true then return true
        if(foundLeft || foundRight) {
            return true;
        }

        // if foundLeft -> false and foundRight -> false then remove from the path
        path.remove(path.size()-1);
        return false;
    }

    /*****
     * Lowest Common Ancestor -> Approach one
     * time complexity => O(n)
     * space complexity -> O(n) because we used 2 ArrayList
     * *****/ 
    public static Node lca(Node root, int n1, int n2) {
        ArrayList<Node> path1 = new ArrayList<>();
        ArrayList<Node> path2 = new ArrayList<>();

        getPath(root, n1, path1);   // get path1 -> O(n)
        getPath(root, n2, path2);   // get path2 -> O(n)

        // last common ancestor
        int i = 0;
        for(; i<path1.size() && i<path2.size(); i++) {
            if(path1.get(i) != path2.get(i)) {  
                break;
            }
        }

        /********
         * last equal node => (i-1)th
         * because above loop will break 
         * when path1.get(i) != path2.get(i) -> not equal to
         * ********/ 
        Node lca = path1.get(i-1);

        return lca;

    }

    /********
     * Lowest common Ancestor -> Approach 2
     * Time complexity = O(n)
     * Space complexity = O(1)
     * *********/ 
    public static Node lca2(Node root, int n1, int n2) {
        // base case
        if(root == null || root.data == n1 || root.data == n2) {
            return root;
        }

        // check for the left and right
        Node leftLca = lca2(root.left, n1, n2);
        Node rightLca = lca2(root.right, n1, n2);

        // if leftLca == null then return rightLca ans vice versa
        if(leftLca == null) {
            return rightLca;
        }

        // if rightLca == null then return leftNull ans vice versa
        if(rightLca == null) {
            return leftLca;
        }

        return root;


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

        int n1 = 4, n2 = 6;
        // System.out.println(lca(root, n1, n2).data);
        System.out.println(lca2(root, n1, n2).data);
    }
}
