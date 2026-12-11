public class Transform_SumTree {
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

    public static int sumTree(Node root) {
        // base case
        if(root == null) {
            return 0;
        }

        // recursion part
        int leftSum = sumTree(root.left);
        int rightSum = sumTree(root.right);

        // these two lines are important because without it, it will give null exception error
        int newLeft = root.left == null ? 0 : root.left.data;
        int newRight = root.right == null ? 0 : root.right.data;

        int currData = root.data;
        root.data = newLeft + leftSum + newRight + rightSum;

        return currData;
    }

    public static void preOrder(Node root) {
        // base case
        if(root == null) {
            return ;
        }

        System.out.print(root.data+" ");
        preOrder(root.left);
        preOrder(root.right);
    }
    public static void main(String[] args) {
         /*******
                1
               / \
              2   3
             / \ / \
            4  5 6  7

            expected sum tree is :
                27
               /  \
              9    13
             / \   / \
            0   0  0   0
         
         *******/
        Node root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);

        sumTree(root);
        preOrder(root);
    }
}
