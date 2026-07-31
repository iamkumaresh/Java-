import java.util.Deque;
import java.util.LinkedList;

public class DequeQueue {
     public static void main (String[] args) {
        Deque<Integer> deq = new LinkedList<>();
        deq.addLast(1); // Enqueue
        deq.addLast(2); // Enqueue
        deq.addLast(3); // Enqueue
        deq.addLast(4); // Enqueue

        while(!deq.isEmpty()) {
            System.out.print(deq.getFirst()); // Peek
            deq.removeFirst(); // Dequeue
        }
    }
}
