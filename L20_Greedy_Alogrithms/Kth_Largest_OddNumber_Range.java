public class Kth_Largest_OddNumber_Range {
    public static int KthOdd(int[] range, int k) {
        if(k <= 0) {
            return 0;
        }

        int L = range[0];
        int R = range[1];

        if((R & 1) != 0) { // checking R is odd using bit manipulation 
            int count = (R - L + 2)/2;  // no. of odd in the range
            if(k > count) {
                return 0;
            }
            return R-2*k+2; // main logic if R is already odd at first
        } else {    // if R is even
            int count = (R - L + 1)/2;  // no. of odd in the range
            if(k > count) {
                return 0;
            }
            return R-2*k+1; // main logic if R is even at first
        }

    }
    public static void main(String[] args) {
        /**************
         * Kth largest odd number in a given range =>
         * We have two variables L and R, indicating a range of integers from L to R inclusive,
         * and a number K, the task is to find Kth largest odd number. 
         * If K > number of odd numbers in the range L to R then return 0.
         * 
         * Sample Input 1 : L = -3, R = 3, K = 1
         * Sample Output 1 : 3
         * 
         * Time Complexity => O(1)
         * Space Complexity => O(1)
         * *****************/
        int[] range = {-3, 3};
        int K = 4;
        System.out.println(KthOdd(range, K));
    } 
}
