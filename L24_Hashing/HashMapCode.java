import java.util.*;

public class HashMapCode {
    static class HashMap1<K,V> { // generic `K = key` and `V = value`
        private class Node {
            K key;
            V value;

            public Node(K key, V value) {
                this.key = key;
                this.value = value;
            }
        }

        private int n;  // n (no. of nodes of ll in entire HashMap)
        private int N;  // N (no. of size in buckets)
        private LinkedList<Node> buckets[]; // N = buckets.length (size of buckets which is an array)

        @SuppressWarnings("unchecked")
        public HashMap1() {  // constructor
            this.N = 4; // array size
            this.buckets = new LinkedList[4];
            for(int i=0; i<4; i++) {    // initialized empty LinkedList to every index of buckets
                this.buckets[i] = new LinkedList<>();
            }
        }

        // hashFunction
        private int hashFunction(K key) {
            int hc = key.hashCode();    // hashing the key
            // it might return -ve or +ve value so 
            return Math.abs(hc) % N; // when % by size then it will give me randoms within size
        }

        // searchInLL
        private int searchInLL(K key, int bi) {
            LinkedList<Node> ll = buckets[bi];  // go to ll of bi index which has the key
            int dataIdx = 0;
            for(int i=0; i<ll.size(); i++) {
                Node node = ll.get(i);
                /**
                 * With objects like String or custom K types, == checks reference equality (same memory address), not value equality.
                 * Using Objects.equals(node.key, key) 
                 * (or node.key.equals(key) for non-null keys) is safer in Java.
                 * **/
                if(Objects.equals(node.key, key)) { 
                    return dataIdx;
                } 
                dataIdx++;
            }

            return -1; // if key does not exit
        }

        // rehashing -> to optimized the prev HashMap
        @SuppressWarnings("unchecked")
        private void rehash() {
            LinkedList<Node> oldBucket[] = buckets;
            buckets = new LinkedList[2*N];  // create new buckets array
            N = 2*N;
            for(int i=0; i<buckets.length; i++) {
                buckets[i] = new LinkedList<>();
            }

            // Reset total node count before re-inserting with put()
            n = 0;

            // put nodes -> add in new buckets from oldBucket
            for(int i=0; i<oldBucket.length; i++) {
                LinkedList<Node> ll = oldBucket[i]; // ll of olfBucket[i]
                for(int j=0; j<ll.size(); j++) {   
                    Node node = ll.get(j);
                    put(node.key, node.value);
                }
            }
        }

        // put() in HashMap -> O(lambda) -> O(1)
        public void put(K key, V value) {
            int bi = hashFunction(key); // 0 to size-1
            int di = searchInLL(key, bi);   // valid; or -1(if there is no that key in LL) 

            if(di != -1) {
                Node node = buckets[bi].get(di);
                node.value = value; // update
            } else {
                // create new node in ll of bucket index
                buckets[bi].add(new Node(key, value));
                n++; // ll size increase while adding new nodes
            }

            // find threshold value (limit)
            double lambda = (double)n/N;
            if(lambda > 2.0) {
                rehash();
            }
        }

        // containsKey -> O(1)
        public boolean containsKey(K key) {
            int bi = hashFunction(key); // 0 to size-1
            int di = searchInLL(key, bi);   // valid; or -1(if there is no that key in LL) 

            if(di != -1) {  // valid 
                return true; 
            } else {
                return false;
            }
        }

        // remove() -> O(1)
        public V remove(K key) {
            int bi = hashFunction(key); // 0 to size-1
            int di = searchInLL(key, bi);   // valid; or -1(if there is no that key in LL) 

            if(di != -1) {  // valid 
                Node node = buckets[bi].remove(di); 
                n--;    // need to update the size of ll
                return node.value;
            } else {
                return null;
            }
        }

        // get() -> O(1)
        public V get(K key) {
            int bi = hashFunction(key); // 0 to size-1
            int di = searchInLL(key, bi);   // valid; or -1(if there is no that key in LL) 

            if(di != -1) {  // valid 
                Node node = buckets[bi].get(di); 
                return node.value;
            } else {
                return null;
            }
        }

        // keySet()
        public ArrayList<K> keySet() {
            ArrayList<K> keys = new ArrayList<>();

            for(int i=0; i<buckets.length; i++) {
                LinkedList<Node> ll = buckets[i];
                for(Node node : ll) {
                    keys.add(node.key);
                }
            }

            return keys;
        }

        // isEmpty
        public boolean isEmpty() {
            return n==0;
        }

    }
    public static void main(String[] args) {
        HashMap1<String, Integer> hm = new HashMap1<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        // ketSet
        ArrayList<String> keys = hm.keySet();
        for(String key : keys) {
            System.out.println(key);
        }

        // get
        System.out.println(hm.get("India"));

        // remove
        System.out.println(hm.remove("Nepal"));
        System.out.println(hm.get("Nepal"));
    }
}
