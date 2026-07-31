
public class linkedlist1 {
    public static class Node {
        int data;
        Node next;

        public Node (int data) {
            this.data = data;
            this.next = null;
        }
    }
    public static Node head;
    public static Node tail;
    public static int size;

    // Add First 

    public void addFirst(int data) {
        // Step -1
        Node newNode = new Node(data);
        size++;
        if(head == null) {
            head = tail = newNode;
            return;
        }
        // Step - 2
        newNode.next = head;    // Link
        // Step - 3 
        head = newNode;

    }

    // Add last 

    public void addLast(int data) {
        // Step 1 - Create a node
        Node newNode = new Node(data);
        size++;
        if(head == null) {
            head = tail = newNode;
            return;
        }
        // Step - 2 (Linking)
        tail.next = newNode;
        // Step - 3 
        tail = newNode;
    }

    // Print Linked List

    public void print() {
        if(head == null) {
            System.out.println("Linked List is empty..");
            return;
        }
        Node temp = head;
        while(temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    // Add in the middle of the linked list

    public void add(int idx, int data) {
        if(idx==0) {
            addFirst(data);
            return;
        }
        // Create node 
        Node newNode = new Node(data);
        size++;
        Node temp = head;
        int i =0;

        while(i<idx-1) {
            temp = temp.next;
            i++;
        }

        // Linking
        newNode.next = temp.next;
        temp.next = newNode;
        
    }

    // Remove First

    public static int removeFirst() {
        if(size == 0) {
            System.out.println("Linked List is empty..");
            return Integer.MIN_VALUE;
        } else if(size ==1) {
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        int val = head.data;
        head = head.next;
        size--;
        return val;
    }

    // Remove last

    public static int removeLast() {
        if(size == 0) {
            System.out.println("Linked List is empty..");
            return Integer.MIN_VALUE;
        } else if(size ==1) {
            int val = head.data;
            head = tail = null;
            size--;
            return val;
        }
        Node prev = head;
        for(int i=0;i<size-2; i++) {
            prev = prev.next;
        }
        int val = tail.data;
        prev.next = null;
        size--;
        tail = prev;
        return val;
    }
    
    // Search Iterative 

    public static int searchIterative(int key) {
        Node temp = head;
        int i =0;
        while(temp != null) {
             if(temp.data == key) {
                return i;
            } else {
                temp = temp.next;
                i++;
            }
        }
        return -1;
    }

    // Search Recursive

    public int helper(Node head, int key) {
        if(head == null) {
            return -1;          // Base Case 
        } else if (head.data == key) {
            return 0;
        }
        int idx = helper(head.next, key);
        if(idx==-1) {
            return -1;
        }

        return idx+1;
    }
    public int serachRecursive(int key) {
        return helper(head,key);
    }

    // Reverse a Linked List

    public void reverse() {
        Node prev = null;
        Node curr = tail = head;
        Node nxt;

        while(curr != null) {
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }
        head = prev;
    }

    // Find & Remove nth node from End

    public void removeNthEnd ( int n) {
        if(n==size) {
            head = head.next;
            return;
        }
        int i =1;
        int iToFind = size-n;
        Node prev = head;
        while(i<iToFind) {
            prev = prev.next;
            i++;
        }
        prev.next = prev.next.next;
    }

    // Find Mid
    public Node findMid(Node head) {
        Node slow = head;
        Node fast = head;
        while(fast != null && fast.next != null) {
            slow = slow.next; // +1
            fast = fast.next.next;  // +2
        }
        return slow;
    }

    // Check Palindrome

    public boolean checkPalindrome() {
        if(head == null || head.next==null) {
            return true;
        }

        // Step 1 - find middle node 
        Node midNode = findMid(head);

        // Step 2 - reverse 2nd half
        Node prev = null;
        Node curr = midNode;
        Node nxt;

        while(curr != null) {
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }
        Node right = prev;
        Node left = head;

        // Step - 3 check left & right
        
        while (right != null) {
            if(left.data != right.data) {
                return false;
            } 
            left = left.next;
            right = right.next;
        }
        
        return true;
    }

    // Part - 2

    public static boolean isCycle() {
        Node slow = head;
        Node fast = head;

        while(fast!= null && fast.next != null) {
            slow = slow.next;   // +1
            fast = fast.next.next; // +2
            if(slow == fast) {
                return true;    // Cycle Exist
            }
        }

        return false;       // Cycle doesn't exist..
    }

    // Remove a Loop/Cycle in a linked list

    public static void removeCycle() {
        // Detect Cycle 
        Node slow = head;
        Node fast = head;
        Node prev = null;
        boolean cycle = false;

        while(fast!= null && fast.next != null) {
            slow = slow.next;   // +1
            fast = fast.next.next;  // +2
            if(slow==fast) {
                cycle =true;
                break;
            } 
        }
        if(cycle==false) {
            return;
        }
        // Find Meeting Point 
        slow = head;
        while(slow != fast) {
            prev = fast;
            slow = slow.next;
            fast = fast.next;
        }

        // set last node next to null
        prev.next = null;
    }

    // Merge Sort on Linked List

    public Node getMid(Node head) {
        Node slow = head;
        Node fast = head.next;

        while (fast != null & fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow; //mid node 
    }

    private Node merge(Node head1, Node head2) {
        Node mergedLL = new Node(-1);
        Node temp = mergedLL;

        while(head1 != null && head2 != null) {
            if(head1.data <= head2.data) {
                temp.next = head1;
                head1 = head1.next;
                temp = temp.next;
            } else {
                temp.next = head2;
                head2 = head2.next;
                temp=temp.next;
            }
        } 

        while(head1 != null) {
            temp.next = head1;
            head1 = head1.next;
            temp = temp.next;
        }

        while (head2 != null) {
            temp.next = head2;
            head2 = head2.next;
            temp = temp.next;
        }
        return mergedLL.next;
    }

    public Node mergeSort(Node head) {
        if(head==null || head.next == null) {
            return head;
        }
        // find mid
        Node mid = getMid(head);
        // Left & Right MS
        Node rightHead = mid.next;
        mid.next = null;
        Node newLeft = mergeSort(head);
        Node newRight = mergeSort(rightHead);
        // merge
        return merge(newLeft, newRight);
    }

    // Zig-Zag Linked List

    public void zigZag() {
        // find mid
        Node slow = head;
        Node fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node mid = slow;
        // Reverse 2nd half
        Node curr = mid.next;
        mid.next = null;
        Node prev = null;
        Node nxt;
        
        while(curr != null) {
            nxt = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nxt;
        }

        Node left = head;
        Node right = prev;
        Node nextL, nextR;
        // alt merge

        while (left != null && right != null) {
            nextL = left.next;
            left.next = right;
            nextR = right.next;
            right.next = nextL;

            left = nextL;
            right = nextR;
        }
    }
    public static void main(String[] args) {
        linkedlist1 ll = new linkedlist1();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        // ll.add(2, 9);
        // ll.print();
        // System.out.println(ll.size);
        // ll.removeFirst();
        // ll.print();
        // ll.removeLast();
        // ll.print();
        // System.out.println(ll.serachRecursive(3));
        // System.out.println(ll.serachRecursive(5));
        // ll.reverse();
        // ll.print();
        // ll.removeNthEnd(2);
        // ll.print();
        // ll.addLast(1);
        // ll.addLast(2);
        // ll.addLast(3);
        // ll.addLast(1);
        ll.print();
        // System.out.println(ll.checkPalindrome());

        // head = new Node(1);
        // Node temp = new Node(3);
        // head.next = temp;
        // head.next.next = new Node (3);
        // head.next.next.next = temp;
        // System.out.println(isCycle());
        // removeCycle();
        // System.out.println(isCycle());

        // ll.head = ll.mergeSort(ll.head);
        ll.zigZag();
        ll.print();
    }
}
