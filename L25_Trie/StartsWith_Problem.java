public class StartsWith_Problem {
    static class Node {
        Node children[] = new Node[26];
        boolean eow = false;
        public Node() {
            for(int i=0; i<26; i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    // insert
    public static void insert(String word) {
        Node curr = root;
        for(int level=0; level<word.length(); level++) {
            int idx = word.charAt(level) - 'a';
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }
            curr = curr.children[idx];
        }
        curr.eow = true;
    }

    // search
    public static boolean search(String key) {
        Node curr = root;
        for(int level=0; level<key.length(); level++) {
            int idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null) {
                return false;
            }
            curr = curr.children[idx];
        }

        return curr.eow == true;
    }

    // startsWith -> O(L) same as search logic but no need to check for eow
    public static boolean startsWith(String prefix) {
        Node curr = root;
        for(int i=0; i<prefix.length(); i++) {
            int idx = prefix.charAt(i) - 'a';
            if(curr.children[idx] == null) {
                return false;
            } 
            curr = curr.children[idx];
        }

        // there is no need to check for endOfWord = true
        return true;
    }
    public static void main(String[] args) {
        String words[] = {"apple", "app", "mango", "woman"};

        for(int i=0; i<words.length; i++) {
            insert(words[i]);
        }
        String prifix1 = "app";
        String prifix2 = "moon";

        System.out.println(startsWith(prifix1));
        System.out.println(startsWith(prifix2));
    }
}
