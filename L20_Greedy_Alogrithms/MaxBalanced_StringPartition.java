import java.util.ArrayList;

public class MaxBalanced_StringPartition {
    public static void main(String args[]) {
        /**********************
         * Maximum Balanced String Partitions ->
         * We have balanced string str of size N with an equal number of L and R,
         * the task is to find a maximum number X, such that a given string can be partitioned into X balanced substring.
         * A string is called to be balanced if the number of ‘L’s in the string equals the number of ‘R’s
         * 
         * Input : “LRRRRLLRLLRL”
         * Output : 3
         * 
         * Time complexity -> O(n)
         * Spaca complexity -> O(n) as i used ArrayList
         * ***********************/
        String str = "LRRRRLLRLLRL";
        int balanceCount = 0;
        int partitionCount = 0;

        ArrayList<StringBuilder> subset = new ArrayList<>();
        StringBuilder s = new StringBuilder();
        for(int i=0; i<str.length(); i++) {
            if(str.charAt(i) == 'L') {
                balanceCount++; // +1
                s.append('L');
            } else {
                balanceCount--; // -1
                s.append('R');
            }

            if(balanceCount == 0) {
                partitionCount++;
                subset.add(s);  // adding balanced subset to the arrayList
                s = new StringBuilder();    // clear stringBuilder 
            }
        }

        System.out.println("Max number of X balanced substring = "+partitionCount);
        System.out.println(subset);
    }
}
