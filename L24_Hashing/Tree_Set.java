import java.util.*;

public class Tree_Set {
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

        TreeSet<String> ts = new TreeSet<>();
        ts.add("Delhi");
        ts.add("Mumbai");
        ts.add("Noida");
        ts.add("Manipur");
        ts.add("Athokpam");

        // print hashMap
        System.out.println(cities);

        // print LinkedHashSet -> ordered data
        System.out.println(lhs);

        // print TreeSet -> ascending order
        System.out.println(ts);

    }
}
