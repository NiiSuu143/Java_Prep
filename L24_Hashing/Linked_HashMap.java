import java.util.*;

public class Linked_HashMap {
    public static void main(String[] args) {
        // LinkedHashMap -> Ordered data
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        lhm.put("India", 100);
        lhm.put("China", 150);
        lhm.put("US", 50);
        lhm.put("Nepal", 5);
        
        // HashMap -> Unordered data
        HashMap<String, Integer> hm = new HashMap<>();
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);
        hm.put("Nepal", 5);

        System.out.println(lhm);
        System.out.println(hm);
    }
}
