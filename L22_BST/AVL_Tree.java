public class AVL_Tree {
    static class Node {
        int data , height;
        Node left;
        Node right;
        public Node(int data) {
            this.data = data;
            // this.left = this.right = null;
            this.height = 1;
        }
    }
    
    // static root
    public static Node root;

    // height
    public static int height(Node root) {
        if(root == null) {
            return 0;
        }
        return root.height;
    }

    // get balance factor
    public static int getBalance(Node root) {
        if(root == null) {
            return 0;
        }

        return height(root.left) - height(root.right);
    }

    // max 
    public static int max(int a, int b) {
        return (a > b) ? a : b;
    }

    // right rotate subtree rooted with y
    public static Node rightRotation(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        // perform roatation
        x.right = y;
        y.left = T2;

        // update height
        y.height = max(height(y.left), height(y.right)) + 1;
        x.height = max(height(x.left), height(x.right)) + 1;

        // return new root
        return x;
    }

    // left rotate subtree rooted with x
    public static Node leftRotation(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        // perform rotation
        y.left = x;
        x.right = T2;

        // update height
        x.height = max(height(x.left), height(x.right)) + 1;
        y.height = max(height(y.left), height(y.right)) + 1;

        // return new root
        return y;
    }
    
    // insert 
    public static Node insert(Node root, int key) {
        // base case
        if(root == null) {
            return new Node(key);
        }

        if(key < root.data) {
            root.left = insert(root.left, key);
        } else if(key > root.data) {
            root.right = insert(root.right, key);
        } else {
            return root;    // duplicate key is not allowed
        }

        // update root height
        root.height = 1 + Math.max(height(root.left), height(root.right));

        // get root's balance factor
        int bf = getBalance(root);

        // Case 1 : left.left case
        if(bf > 1 && key < root.left.data) {
            return rightRotation(root);
        }

        // Case 2 : right.right case
        if(bf < -1 && key > root.right.data) {
            return leftRotation(root);
        }

        // Case 3 : left.right case 
        if(bf > 1 && key > root.left.data) {
            root.left = leftRotation(root.left);
            return rightRotation(root);
        }

        // Case 4 : right.left case
        if(bf < -1 && key < root.right.data) {
            root.right = rightRotation(root.right);
            return leftRotation(root);
        }

        return root;    // if AVL balanced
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
    public static void main(String[] args) {
        root = insert(root, 10);
        root = insert(root, 20);
        root = insert(root, 30);
        root = insert(root, 40);
        root = insert(root, 50);
        root = insert(root, 25);

        /*         AVL Tree
                    
                    30
                   /  \
                 20    40
                /  \     \
               10  25    50

        */

        preorder(root);
    }
}
