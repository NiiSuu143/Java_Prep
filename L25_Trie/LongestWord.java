public class LongestWord {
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

    public static String ans = "";
    // longestWord
    public static void longestWord(Node root, StringBuilder temp) {
        // base case
        if(root == null) {
            return ;
        } 

        /***
         * lexicographically smaller -> bcoz we loop from 0 to 26
         * if we want lexicographically larger then loop from 25 to 0;
         * just reverse the loop
         * ***/ 
        for(int i=0; i<26; i++) {   // a, b, c, d....
            if(root.children[i] != null && root.children[i].eow == true) {
                char ch = (char)(i + 'a');
                temp.append(ch);
                if(temp.length() > ans.length()) {
                    ans = temp.toString();
                }
                // recursive call
                longestWord(root.children[i], temp);
                // backtrack -> delete last char of temp
                temp.deleteCharAt(temp.length()-1); 
            }
        }
    }

    public static void main(String[] args) {
        String words[] = {"a", "banana", "app", "appl", "ap", "apply", "apple"};

        for(int i=0; i<words.length; i++) {
            insert(words[i]);
        }

        longestWord(root, new StringBuilder());
        System.out.println("ans = "+ans);
    }
}
