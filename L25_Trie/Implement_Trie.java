public class Implement_Trie {
    static class Node {
        Node[] children = new Node[26];   // 26 char ('a' to 'z')
        boolean eow = false;    // endOfWord

        Node() {
            // at very first need to assign null 
            for(int i=0; i<26; i++) {
                children[i] = null;
            }
        }
    }

    public static Node root = new Node();

    // insert -> O(L) where L is the length of largest word in array
    public static void insert(String word) { 
        Node curr = root;
        for(int level=0; level<word.length(); level++) {
            int idx = word.charAt(level) - 'a';
            // if root's children[idx] is null then
            if(curr.children[idx] == null) {
                curr.children[idx] = new Node();
            }

            curr = curr.children[idx];
        }

        // need to assign endOfWord = ture at the end of word
        curr.eow = true;
    }

    // search in Trie tree -> O(L)
    public static  boolean search(String key) {
        Node curr = root;
        for(int level=0; level<key.length(); level++) {
            int idx = key.charAt(level) - 'a';
            if(curr.children[idx] == null) {
                return false;
            }

            curr = curr.children[idx];
        }

        // need to check endOfWord is true or not
        return curr.eow == true;
    }
    public static void main(String[] args) {
        String words[] = {"the", "a", "there", "their", "any", "thee"};
        for(int i=0; i<words.length; i++) {
            insert(words[i]);
        }

        System.out.println(search("any"));
        System.out.println(search("thor"));
    }
}
