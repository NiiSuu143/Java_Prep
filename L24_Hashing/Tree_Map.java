import java.util.*;


public class Tree_Map {
    public static void main(String[] args) {
        /***
         * TreeMap -> O(logn)
         * TreeMap is implemented using Red Black Tree 
         * which is a BST (self balancing tree)
         * It arranged data in alphabetical order
         * ***/ 
        TreeMap<String, Integer> tm = new TreeMap<>();
        tm.put("India", 100);
        tm.put("China", 150);
        tm.put("US", 50);
        tm.put("Nepal", 5);
        
        // HashMap -> Unordered data
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        System.out.println(tm);
        System.out.println(hm);
    }
}
