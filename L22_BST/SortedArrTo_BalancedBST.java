public class SortedArrTo_BalancedBST {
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

    // create balance BST -> O(n)
    public static Node createBST(int[] arr, int st, int end) {
        // base case
        if(st > end) {
            return null;
        }

        // find mid
        int mid = (st+end)/2;
        Node root = new Node(arr[mid]);

        // left part
        root.left = createBST(arr, st, mid-1);
        // right part
        root.right = createBST(arr, mid+1, end);
        
        return root;
    }

    // preorder sequence
    public static void preorder(Node root) {
        // base case
        if(root == null) {
            return ;
        }

        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }

    public static void main(String args[]) {
        // sorted array is given
        int[] arr = {3, 5, 6, 8, 10, 11, 12};
        /*
                     8
                   /   \
                  5     11
                 / \   /  \
                3   6 10  12
            expected BST
        */
        
        Node root = createBST(arr, 0, arr.length-1);
        preorder(root);
        System.out.println();


    }
}
