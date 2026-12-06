import java.util.Arrays;
public class Lexico_SmallestString {

    public static String laxicSmall(int n, int k) {
        char[] arr = new char[n];
        Arrays.fill(arr, 'a');  // fill 'a' to every slot of char arr

        // each position already start with 'a'(value 1), so we have (k - n) extra point to distribute
        int remaining = k - n;

        for(int i=n-1; i>=0; i--) {
            // 'a' is 1 so, max extra we can add to arr is 'z' (26) -> 25
            int add = Math.min(remaining, 25);
            arr[i] = (char)('a' + add);
            remaining -= add;
        }

        return new String(arr);
    }
    public static void main(String[] args) {
        /************************
         * Lexicographically smallest string of length N and sum K ->
         * We have two integers N and K. The task is to print the lexicographically smallest string of
         * length N consisting of lower-case English alphabets such that the sum of the characters of
         * the string equals to K where ‘a’ = 1, ‘b’ = 2, ‘c’ = 3, ….. and ‘z’ = 26.
         * 
         * Sample Input 1 : N = 5, K = 42
         * Sample Output 1 : aaamz
         * *********************/

        int N = 5, K = 42;
        System.out.println(laxicSmall(N, K));
    }
}
