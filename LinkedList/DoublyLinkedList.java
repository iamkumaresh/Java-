class DoublyLinkedList {
    public class Node {
        int data;
        Node next;
        Node prev;

        public Node (int data) {
            this.data = data;
            this.next = null;
            this.prev = null;
        }
    }

    public static Node head;
    public static Node tail;
    public static int size;

    // add First 
    public void addFirst(int data) {
        Node newNode = new Node(data);
        size++;
        if(head == null) {
            head = tail = newNode;
            return;
        }
        newNode.next = head;
        head.prev = newNode;
        head = newNode;
    }

    // add Last 
    public void addLast(int data) {
        Node newNode = new Node(data);
        size++;
        if(head == null) {
            head = tail = newNode;
            return;
        }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    // remove First
    public int removeFirst() {
        if(head == null) {
            return -1;
        }
        if (size == 1) {
            int val = head.data;
            head = tail = null;
            size --;
            return val;
        }
        int val = head.data;
        head = head.next;
        head.prev = null;
        size --;
        return val;
    } 
    
    // remove Last

    public int removeLast() {
        if(head == null) {
            return -1;
        }
        if (size == 1) {
            int val = tail.data;
            head = tail = null;
            size --;
            return val;
        }
        int val = tail.data;
        tail = tail.prev;
        tail.next = null;
        return val;
    }

    // Print 
    public void printLL() {
        Node temp = head;
        System.out.print("null <-> ");
        while(temp != null) {
            System.out.print(temp.data + " <-> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Reverse Linked List 

    public void reverseLL() {
        Node curr = head;
        Node prev = null;
        Node next;

        while(curr != null ) {
            next = curr.next;
            curr.next = prev;
            curr.prev = next;
            prev = curr;
            curr = next;
        }
        head = prev;
    }

    public static void main(String[] args) {
        DoublyLinkedList dLL = new DoublyLinkedList();
        dLL.addFirst(1);
        dLL.addFirst(2);
        dLL.addFirst(3);
        dLL.addFirst(4);
        dLL.addLast(5);
        dLL.addLast(6);
        dLL.addLast(7);
        dLL.printLL();
        // System.out.println(dLL.size);

    //     int val = dLL.removeLast();
        
    //     if(val ==-1) {
    //         System.out.println("Linked List is empty..");
    //     } else {
    //         System.out.println("Deleted data is " + val);
    //     }
    //     dLL.printLL();
        dLL.reverseLL();
        dLL.printLL();
    }

}