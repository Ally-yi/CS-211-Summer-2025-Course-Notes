package CS211.week5;
import java.util.LinkedList;
import java.util.Queue;
//Queue --- First In First Out

public class QueueExample {
    public static void main(String[] args) {
        // Create a queue using LinkedList
        Queue<String> queue = new LinkedList<>();

        // Enqueue elements (add to the rear of the queue)
        queue.add("Apple");
        queue.add("Banana");
        queue.add("Cherry");

        // Print the current queue
        System.out.println("Queue after enqueuing: " + queue); // [Apple, Banana, Cherry]

        // Peek at the front element without removing it
        System.out.println("Front element (peek): " + queue.peek()); // Apple

        // Dequeue an element (remove from the front)
        String removed = queue.remove();
        System.out.println("Removed element: " + removed); // Apple
        System.out.println("Queue after removing: " + queue); // [Banana, Cherry]

        // Check if the queue is empty
        System.out.println("Is the queue empty? " + queue.isEmpty()); // false

        // Get the size of the queue
        System.out.println("Queue size: " + queue.size()); // 2
    }
}
