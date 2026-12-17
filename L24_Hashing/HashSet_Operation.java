import java.util.HashSet;

public class HashSet_Operation {
    public static void main(String[] args) {
        HashSet<Integer> set = new HashSet<>();

        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(2); // won't add because duplicate
        set.add(1); // won't add because duplicate
        
        System.out.println(set);
        System.out.println("size = "+set.size());

        if(set.contains(2)) {
            System.out.println("set contains 2");
        }

        // remove 
        set.remove(3);
        System.out.println(set);

        if(set.contains(3)) {
            System.out.println("set contains 3");
        }
        
        System.out.println(set.contains(5));    // false

        System.out.println("is empty : "+set.isEmpty());

    }
}
