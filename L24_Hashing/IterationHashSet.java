import java.util.*;


public class IterationHashSet {
    public static void main(String[] args) {
        HashSet<String> cities = new HashSet<>();
        cities.add("Delhi");
        cities.add("Mumbai");
        cities.add("Noida");
        cities.add("Manipur");
        cities.add("Athokpam");

        // Iterator it = cities.iterator();
        // while(it.hasNext()) {
        //     System.out.println(it.next());
        // }

        // enhanced for loop (advanced loop)
        for(String city : cities) {
            System.out.println(city);
        }
    }
}
