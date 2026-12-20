import java.util.*;

public class LRU_Cache {
    private static class Node {
        int key;
        int value;
        Node prev;
        Node next;
        Node(int key, int value) {
            this.key = key;
            this.value = value;
            this.prev = null;
            this.next = null;
        }
    }

    private final int capacity;
    private final Map<Integer, Node> map;
    private final Node head;
    private final Node tail;


    public LRU_Cache(int capacity) {
        this.capacity = capacity;
        this.map = new HashMap<>();
        this.head = new Node(0, 0);
        this.tail = new Node(0, 0);
        head.next = tail;
        tail.prev = head;

    }

    // remove -> break the node from the doubly linkedlist
    private void remove(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // insertToFront
    private void insertToFront(Node node) {
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
    }

    // get
    public int get(int key) {
        Node node = map.get(key);
        if(node == null) {
            return -1;
        }
        remove(node);
        insertToFront(node);
        return node.value;
    }

    public void put(int key, int value) {
        Node existing = map.get(key);
        // if value is not null
        if(existing != null) {
            existing.value = value; // update new value
            remove(existing);;
            insertToFront(existing);
            return ;
        }

        // check capacity condition
        if(map.size() == capacity) {
            Node lru = tail.prev;   // least used node
            remove(lru);
            map.remove(lru.key);
        }

        Node newNode = new Node(key, value);
        insertToFront(newNode);
        map.put(key, newNode);
    }

    // print
    private void printState(String step) {
        System.out.print(step + " -> list (newest to oldest): ");
        Node curr = head.next;
        while (curr != tail) {
            System.out.print("[" + curr.key + "=" + curr.value + "] ");
            curr = curr.next;
        }
        System.out.println("| map keys: " + map.keySet());
    }
    public static void main(String[] args) {
        LRU_Cache cache = new LRU_Cache(2);

        cache.put(1, 100);
        cache.printState("put(1, 100)");

        cache.put(2, 200);
        cache.printState("put(2, 200)");

        System.out.println("get(1) returned: " + cache.get(1));
        cache.printState("after get(1)");

        cache.put(1, 999);
        cache.printState("put(1, 999)");

        cache.put(3, 300);
        cache.printState("put(3, 300) [evicts key 2]");

        System.out.println("get(2) returned: " + cache.get(2));
    }
}
