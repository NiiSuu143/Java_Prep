public class Validate_BST {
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

    // validate BST
    public static boolean isValidate(Node root, Node min, Node max) {
        // base case 
        if(root == null) {
            return true;
        }

        if(min != null && root.data <= min.data) {  
            return false;
        } else if(max != null && root.data >= max.data) {  
            return false;
        }

        return isValidate(root.left, min, root) 
        && isValidate(root.right, root, max);
    }
   
    public static void main(String[] args) {
        int values[] = {5, 3, 1, 4, 6, 7};
        Node root = null;

        for(int i=0; i<values.length; i++) {
            root = buildTree(root, values[i]);
        }
        inorder(root);
        System.out.println();

        if(isValidate(root, null, null)) {  // node min and max = null
            System.out.println("BTS is valid...");
        } else {
            System.out.println("BST is not valid");
        }
        
    }
}
