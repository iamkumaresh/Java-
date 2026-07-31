import java.util.PriorityQueue;

public class ConnectNRopes {
    public static void main(String[] args) {
        int ropes[] = {2,3,3,4,6};
        PriorityQueue<Integer> pq = new PriorityQueue<>();
        int finalCost = 0;
        for(int i=0; i<ropes.length; i++) {
            pq.add(ropes[i]);
        }
        while(pq.size()>1) {
            int cost = pq.remove()+pq.remove();
            pq.add(cost);
            finalCost +=cost;
        }
        System.out.println("Total Cost : " + finalCost);
    }
}
