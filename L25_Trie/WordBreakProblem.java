public class WordBreakProblem {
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

    // wordBreak() -> O(L)
    public static boolean wordBreak(String key) {   
        /**
         * base case -> when going deep inside the recursion
         * and whole key is in 1st part and 2nd part is empty then 
         * return true;
         * ***/ 
        if(key.length() == 0) {
            return true;
        }
        
        // why i = 1 bcoz in key.substring(0, i=0) it will be invalid
        for(int i=1; i<=key.length(); i++) {
            if(search(key.substring(0, i)) && 
                wordBreak(key.substring(i))) {
                    return true;
                }
        }

        return false;
    }

    public static void main(String[] args) {
        String[] words = {"i", "like", "sam", "samsung", "mobile"};
        for(int i=0; i<words.length; i++) {
            insert(words[i]);
        }

        String key = "ilikesamsung";
        System.out.println(wordBreak(key));
    }
}
