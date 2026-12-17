import java.util.HashSet;
import java.util.LinkedHashSet;

public class Linked_HashSet {
    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Manipur");
        cities.add("Athokpam");

        LinkedHashSet<String> lhs = new LinkedHashSet<>();
        lhs.add("Delhi");
        lhs.add("Mumbai");
        lhs.add("Noida");
        lhs.add("Manipur");
        lhs.add("Athokpam");

        // print hashMap
        for(String city : cities) {
            System.out.println(city);
        }

        System.out.println();

        // print LinkedHashSet
        for(String city : lhs) {
            System.out.println(city);
        }

    }
}
