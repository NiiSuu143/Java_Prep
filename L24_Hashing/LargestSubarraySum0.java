import java.util.HashMap;

public class LargestSubarraySum0 {
    public static void main(String[] args) {    // O(n)
        int arr[] = {15, -2, 2, -8, 1, 7, 10, 23};

        HashMap<Integer, Integer> map = new HashMap<>();
        // (sum, idx) -> HashMap

        int sum = 0;
        int len = 0;

        for(int j=0; j<arr.length; j++) {
            sum += arr[j];
            if(map.containsKey(sum)) {
                int i = map.get(sum);
                len = Math.max(len, j - i);
            } else {
                map.put(sum, j);
            }
        }

        // largest subarray with sum as 0 is {-2, 2, -8, 1, 7}
        System.out.println("Largest subarray with sum as 0 = "+len);
    }
}
