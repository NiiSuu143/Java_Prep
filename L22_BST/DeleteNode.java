public class DeleteNode {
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

    // build node 
    public static Node buildBST(Node root, int val) {
        if(root == null) {
            root = new Node(val);
            return root;
        }

        if(root.data > val) {
            // left subtree
            root.left = buildBST(root.left, val);
        } else {
            // right subtree
            root.right = buildBST(root.right, val);
        }
        return root;
    }

    public static void inOrder(Node root) {
        // base case
        if(root == null) {
            return ;
        }

        inOrder(root.left);
        System.out.print(root.data+" ");
        inOrder(root.right);
    }

    // search Node
    public static Node searchNode(Node root, int key) {
        // base case
        if(root == null) {
            return null;
        }

        if(root.data == key) {
            return root;
        }

        if(root.data > key) {
            return searchNode(root.left, key);
        } else {
            return searchNode(root.right, key);
        }
    }
    
    // find inorder successor
    public static Node findInorderSuccessor(Node root) {
        while(root.left != null) {
            root = root.left;
        }
        return root;
    }

    // delete Node
    public static Node deleteNode(Node root, int val) {
        if(root.data < val) {
            root.right = deleteNode(root.right, val);
        } else if(root.data > val) {
            root.left = deleteNode(root.left, val);
        } else {    // voila case -> the case we found the node which will be deleted
            // case 1 -> leaf node
            if(root.left == null && root.right == null) {
                return null;    // automatically delete the node if return null
            }

            // case 2 -> one child
            if(root.left == null) {
                return root.right;
            } else if(root.right == null) {
                return root.left;
            }

            // case 3 -> both children
            Node IS = findInorderSuccessor(root.right);
            root.data = IS.data;    // replace value with inorder Successor
            root.right = deleteNode(root.right, IS.data);
        }
        return  root;
    }

    public static void main(String[] args) {
        int values[] = {8, 5, 3, 6, 1, 4, 10, 14, 11};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = buildBST(root, values[i]);
        }
        inOrder(root);
        System.out.println();

        int node = 3;
        deleteNode(root, node);

        inOrder(root);
        System.out.println();
    }
}
