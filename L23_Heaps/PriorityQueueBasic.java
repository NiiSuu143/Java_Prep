import java.util.Comparator;
import java.util.PriorityQueue;

public class PriorityQueueBasic {
    public static void main(String[] args) {
        /***
         * PriorityQueue return elements in ascending order by default
         * if we want to return elements in descending order then 
         * use Comparator -> interface in java
         * Systax : Comparator.reverseOrder()
         * **/
        PriorityQueue<Integer> pq = new PriorityQueue<>(Comparator.reverseOrder());

        // add() -> O(logn)
        pq.add(3);
        pq.add(4);
        pq.add(1);
        pq.add(7);

        // print
        while(!pq.isEmpty()) {
            System.out.print(pq.peek()+" ");    // O(1)
            pq.remove();    // O(logn)
        }
    }
}
