import java.util.*;

public class MinHeapOperations {
    static class Heap {
        ArrayList<Integer> arr = new ArrayList<>();

        // add element
        public void add(int data) { // O(logn)
            // add at the last
            arr.add(data);

            int x = arr.size()-1;   // x is child index
            int par = (x-1)/2;  // parent index

            // need to check if x > 0 or not also...
            while(x > 0 && arr.get(x) < arr.get(par)) {  // O(logn)
                // swapping
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                // update x and par for next comparision
                x = par;
                par = (x-1)/2;
            }
        }

        // peek()
        public int peek() {
            return arr.get(0);
        }
        
        // Heapify -> O(logn)
        private void heapify(int i) {
            int left = 2*i+1;
            int right = 2*i+2;
            int minIdx = i;

            // if left child is exist && parent > left child
            if(left < arr.size() && arr.get(minIdx) > arr.get(left)) {
                minIdx = left;
            }

            // if right child is exist && parent > right child
            if(right < arr.size() && arr.get(minIdx) > arr.get(right)) {
                minIdx = right;
            }

            // if minIdx != root of the heap
            if(minIdx != i) {
                // swaping to fix the min heap
                int temp = arr.get(i);
                arr.set(i, arr.get(minIdx));
                arr.set(minIdx, temp);

                // when we fix this root node if there is unfixed remaining then
                heapify(minIdx);
            }
        }

        // remove -> O(logn)
        public int remove() {
            int data = arr.get(0);

            // step1 : swapping 1st & last 
            int temp = arr.get(0);
            arr.set(0, arr.get(arr.size()-1));
            arr.set(arr.size()-1, temp);

            // step2 : delete last 
            arr.remove(arr.size()-1);

            // step3 : heapify
            heapify(0);

            return data;
        }

        // isEmpty
        public boolean isEmpty() {
            return arr.size() == 0;
        }
    }
    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(2);
        h.add(3);
        h.add(4);
        h.add(5);
        h.add(10);
        h.add(1);

        // peek() -> min. or root of MinHeap
        System.out.println(h.peek());

        // print heap
        while(!h.isEmpty()) {
            System.out.print(h.peek()+" ");
            h.remove();
        }
        
    }  
}
