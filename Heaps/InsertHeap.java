import java.util.*;

public class InsertHeap {
    static class Heap {
        public static ArrayList<Integer> arr = new ArrayList<>();

        public void add(int data) { //O(logn)
            arr.add(data);

            int x = arr.size()-1;   // curr index
            int par = (x-1)/2;

            while(arr.get(x)<arr.get(par)) {
                int temp = arr.get(x);
                arr.set(x, arr.get(par));
                arr.set(par, temp);

                x = par;
                par = (x-1)/2;
            }

            
        }

        public int peek() {
            return arr.get(0);
        }

        private void heapify(int i) {
            int left = 2*i+1;
            int right = 2*i+2;
            int minIdx = i;

            if(left<arr.size() && arr.get(minIdx)>arr.get(left)) {
                minIdx = left;
            }

            if(right<arr.size() && arr.get(minIdx)>arr.get(right)) {
                minIdx = right;
            }

            if(minIdx != i) {
                // swap
                int temp = arr.get(minIdx);
                arr.set(minIdx, arr.get(i));
                arr.set(i, temp);
                heapify(i);
            }
        }

        public int remove() {
            // Swap 1st & Last
            int data = arr.get(0);
            arr.set(0, arr.getLast());
            arr.set(arr.size()-1, data);

            //remove last index
            arr.removeLast();

            // heapify
            heapify(0);
            return data;
        }

        public boolean isEmpty() {
            return arr.size()==0;
        }

    }
    public static void main(String[] args) {
        Heap h = new Heap();
        h.add(2);
        h.add(3);
        h.add(4);
        h.add(5);
        h.add(10);
        h.add(6);

        while(!h.isEmpty()) {
            System.out.print(h.peek() + " ");
            h.remove();
        }



        
    }
}
