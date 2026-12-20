import java.util.HashMap;

public class SubarraySum_Equals_K {
    public static void main(String[] args) {    // O(n)
        int arr[] = {10, 2, -2, -20, 10};
        int k = -10;

        HashMap<Integer, Integer> map = new HashMap<>();
        // this is necessary bcoz if subray sum = k then 
        // (sum, count)
        map.put(0, 1);

        int sum = 0; 
        int ans = 0;

        for(int j=0; j<arr.length; j++) {   // O(n)
            sum += arr[j];  // sum(j)
            if(map.containsKey(sum - k)) {  // if sum(i) is contained in map
                ans += map.get(sum - k);    // add count of sum(i) to ans
            } 
            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        System.out.println("Ans = "+ans);
    }
}
