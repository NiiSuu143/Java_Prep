public class UniqueSubstring1 {
    static class Node {     
        Node[] children = new Node[26]; // 'a' to 'z'
        boolean eow = false;    // endOfWord
        public Node() {
            for(int i=0; i<26; i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    // insert in Trie
    public static void insert(String word) {
        Node curr = root;
        for(int level=0; level<word.length(); level++) {
            int idx = word.charAt(level) - 'a';
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }

            curr = curr.children[idx];
        }
        // must assign endOfWord = true;
        curr.eow = true;
    }

    // search in Tries
    public static boolean search(String key) {
        Node curr = root;
        for(int level=0; level<key.length(); level++) {
            int idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null) {
                return false;
            }

            curr = curr.children[idx];
        }
        return curr.eow == true;    // checking eow is true or not
    }

    // countNodes of the Trie -> O(n^2)
    public static int countNode(Node root) {
        // base case
        if(root == null) {
            return 0;
        }

        int count = 0;
        for(int i=0; i<26; i++) {
            if(root.children[i] != null) {
                count += countNode(root.children[i]);
            }
        }

        return count + 1;
    }
    public static void main(String[] args) {
        String str = "ababa";   // count = 10
       
        // Step2 : create a Trie and insert all the suffix of str
        for(int i=0; i<str.length(); i++) {
            //Step1 : find all the suffix of the str
            insert(str.substring(i));
        }

        // count the nodes of the Trie
        System.out.println(countNode(root));
    }
}
