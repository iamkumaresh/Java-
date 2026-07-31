import java.util.Deque;
import java.util.LinkedList;

public class DequeStack {
     public static void main (String[] args) {
        Deque<Integer> deq = new LinkedList<>();
        deq.addLast(1); // Push
        deq.addLast(2); // Push
        deq.addLast(3); // Push
        deq.addLast(4); // Push

        while(!deq.isEmpty()) {
            System.out.print(deq.getLast()); // Peek
            deq.removeLast(); // Pop
        }
    }    
}
