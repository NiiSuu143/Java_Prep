import java.util.*;

public class MajorityElement1 {
    public static void main(String[] args) {
        int nums[] = {1, 3, 2, 5, 1, 3, 1, 5, 1};
        int n = nums.length;
        HashMap<Integer, Integer> map = new HashMap<>();

        for(int i=0; i<nums.length; i++) {
            int numKey = nums[i];
            // if(map.containsKey(numKey)) {   // if numkey is already contained in map
            //     map.put(numKey, map.get(numKey)+1);
            // } else {
            //     map.put(numKey, 1);
            // }

            map.put(numKey, map.getOrDefault(numKey, 0) + 1);
        }

        System.out.println(map);
        System.out.println(map.keySet());

        // find keySet
        // Set<Integer> keySet = map.keySet();
        for(Integer key : map.keySet()) {
            if(map.get(key) > n/3) {
                System.out.println("Majority element = "+key);
            }
        }
    }
}
