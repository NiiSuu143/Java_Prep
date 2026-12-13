import java.util.ArrayList;

public class ConvertBST_ToBalancedBST {
    static class Node {
        int data;
        Node left;
        Node right;
        public Node(int data) {
            this.data = data;
            this.left = this.right = null;
        }
    }

    // create balance BST -> O(n)
    public static Node balencedBST(int[] arr, int st, int end) {
        // base case
        if(st > end) {
            return null;
        }

        // find mid
        int mid = (st+end)/2;
        Node root = new Node(arr[mid]);

        // left part
        root.left = balencedBST(arr, st, mid-1);
        // right part
        root.right = balencedBST(arr, mid+1, end);
        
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

    // inorder sequence 
    public static void getInorder(Node root, ArrayList<Integer> inorder) {
        // base case
        if(root == null) {
            return ;
        }

        getInorder(root.left, inorder);
        inorder.add(root.data);
        getInorder(root.right, inorder); 
    }

    // convert BST to Balanced BST
    public static Node convet2BalancedBST(Node root) {
        // inorder sequence
        ArrayList<Integer> inorder = new ArrayList<>();
        getInorder(root, inorder);

        // copy ArrayList to an newArr or we can just used ArrayList in balencedBST
        int[] newArr = new int[inorder.size()];
        for(int i=0; i<inorder.size(); i++) {
            newArr[i] = inorder.get(i);
        }

        // sorted inorder -> balanced BST
        root = balencedBST(newArr, 0, newArr.length-1);
        return root;
    }
    public static void main(String[] args) {
        /*
                        8
                       / \
                      6   10
                     /     \
                    5       11
                   /         \
                  3           12
            Unbalanced BST
        */
        Node root = new Node(8);
        root.left = new Node(6);
        root.right = new Node(10);
        root.left.left = new Node(5);
        root.right.right = new Node(11);
        root.left.left.left = new Node(3);
        root.right.right.right = new Node(12);
        preorder(root);
        System.out.println();
        /* 
                        8
                      /   \
                     5     11
                    / \   /  \
                   3   6 10   12
            expected output -> balanced BST
        */
        // after balancing the BST
        root = convet2BalancedBST(root);
        preorder(root);
        
    }
}
