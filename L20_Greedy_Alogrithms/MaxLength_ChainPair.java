import java.util.Arrays;
import java.util.Comparator;;

public class MaxLength_ChainPair {  // O(nlogn)
    public static void main(String[] args) {
        int pairs[][] = {{5, 24}, {39, 60}, {5, 28}, {27, 40}, {50, 90}};

        // 2D-Array is sorted on basis of col 2nd
        Arrays.sort(pairs, Comparator.comparingDouble(o -> o[1]));

        int chainLen = 1;   // already selected 1st pair so chain length is 1
        int chainEnd = pairs[0][1];  // last selected pair end or chain end

        for(int i=1; i<pairs.length; i++) {
            if(pairs[i][0] > chainEnd) {
                chainLen++;
                chainEnd = pairs[i][1];
            }
        }

        System.out.println("Max length of chain = "+chainLen);
    }
}
