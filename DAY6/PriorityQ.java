package DAY6;
//poll() : Retrieves and removes the highest-priority head element.
//offer() : Inserts the specified element into this priority queue.
//peek() : Retrieves, but does not remove, the highest-priority head element.

import java.util.PriorityQueue;
public class PriorityQ {
    public static void main(String[] args) {
        // 1. Initialize (smallest item has highest priority by default)
        PriorityQueue<Integer> pq = new PriorityQueue<>();

        // 2. Add elements using offer()
        pq.offer(50);
        pq.offer(10);
        pq.offer(30);

        // 3. Peek at the top priority item without removing it
        System.out.println("Next up: " + pq.peek()); // 10

        // 4. Extract and process elements in priority order
        while (!pq.isEmpty()) {
            System.out.println("Processing: " + pq.poll()); // 10, then 30, then 50
        }
    }
}
