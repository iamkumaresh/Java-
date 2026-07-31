
import java.util.Deque;
import java.util.LinkedList;

public class DequeJCF {
    public static void main (String[] args) {
        Deque<Integer> deq = new LinkedList<>();
        deq.addFirst(1);
        deq.addLast(5);
        deq.getFirst();
        deq.getLast();
        deq.removeFirst();
        deq.removeLast();
    }
}
