import java.util.*;

public class HashMap_Operations {
    public static void main(String args[]) {
        // create
        HashMap<String, Integer> hm = new HashMap<>();

        // insert -> O(1)
        hm.put("India", 100);
        hm.put("China", 150);
        hm.put("US", 50);

        System.out.println(hm);

        // size
        System.out.println("Size = "+hm.size());

        // isEmpty
        System.out.println(hm.isEmpty());

        // get -> O(1)
        int population = hm.get("India");
        System.out.println(population);

        // if we pass key which is not valid then return `null`
        System.out.println(hm.get("Japan"));

        // containsKey -> O(1)
        System.out.println(hm.containsKey("India"));    // return true
        System.out.println(hm.containsKey("Japan"));    // return false

        // remove -> O(1)
        System.out.println("Removed key's value = "+hm.remove("China")); // remove() return its value
        System.out.println(hm);

        // clear
        hm.clear();
        System.out.println(hm);
        System.out.println(hm.isEmpty());
    }
}
