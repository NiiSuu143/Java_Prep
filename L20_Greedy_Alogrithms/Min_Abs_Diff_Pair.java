import java.util.Arrays;;

public class Min_Abs_Diff_Pair {
    public static void main(String[] args) {    // O(nlogn)
        int[] A = {1, 4, 7, 8};
        int[] B = {2, 3, 5, 6};

        Arrays.sort(A);
        Arrays.sort(B);

        int minDiff = 0;
        for(int i=0; i<A.length; i++) {
            minDiff += Math.abs(A[i] - B[i]);   // abs difference of A and B element is adding to the minDiff
        }

        System.out.println("Min. absolute sum of pair = "+minDiff);
    }
}
