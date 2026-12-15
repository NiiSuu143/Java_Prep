import java.util.*;

public class StoreObjects_PQ {
    /********
     * creating new class for student
     * if we want to initialized priority in a class
     * then implements an interface called `Comparable`
     * like comparing among the student then
     * Comparable<Student>
     * ***********/ 
    static class Student implements Comparable<Student> {   // overriding
        String name;
        int rank;

        public Student(String name, int rank) {
            this.name = name;
            this.rank = rank;
        }

        @Override
        public int compareTo(Student s2) {
            return this.rank - s2.rank;
        }
    }
    public static void main(String[] args) {
        PriorityQueue<Student> pq = new PriorityQueue<>();
        pq.add(new Student("Akash", 15));
        pq.add(new Student("Shreya", 5));
        pq.add(new Student("Mukhai", 17));
        pq.add(new Student("Nikhaibi", 24));
        pq.add(new Student("Abii", 1));

        // print the priority queue
        while(!pq.isEmpty()) {
            System.out.println(pq.peek().name+" -> "+pq.peek().rank);
            pq.remove();
        } 
    }
}
