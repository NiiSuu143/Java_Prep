import java.util.*;

public class Union_Intersection_2Array {
    // union -> O(n)
    public static int union(int[] arr1, int[] arr2) {
        HashSet<Integer> set = new HashSet<>();
        for(int i=0; i<arr1.length; i++) {
            set.add(arr1[i]);
        }
        
        for(int i=0; i<arr2.length; i++) {
            set.add(arr2[i]);
        }
        
        System.out.println(set);

        return set.size();
    }

    // intersection -> O(n)
    public static int intersection(int[] arr1, int[] arr2) {
        HashSet<Integer> hs = new HashSet<>();
        // add first array to hashSet
        for(int i=0; i<arr1.length; i++) {
            hs.add(arr1[i]);
        }

        // comparing, count and delete
        HashSet<Integer> intersectionSet = new HashSet<>();
        for(int i=0; i<arr2.length; i++) {
            if(hs.contains(arr2[i])) {
                intersectionSet.add(arr2[i]);
                hs.remove(arr2[i]);
            }
        }

        System.out.println(intersectionSet);
        return intersectionSet.size();
    }
    public static void main(String[] args) {
        int[] arr1 = {7, 3, 9};
        int[] arr2 = {6, 3, 9, 6, 2, 4};

        System.out.println(union(arr1, arr2));
        System.out.println();

        System.out.println(intersection(arr1, arr2));
    }
}
