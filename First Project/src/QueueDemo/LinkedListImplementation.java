package QueueDemo;

class Node {
    int val;
    Node next;
    public Node(int val) {
        this.val=val;
    }
}

class LLQueue {
    private Node head,tail;
    private int size=0;
    public LLQueue() {
        this.head=null;
        this.tail=null;
    }
    public void add(int element) {
        Node temp=new Node(element);
        if (head==null) {
            head=tail=temp;
        } else {
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    public int remove() {
        if (head==null) {
            System.out.println(">Queue is underflow.");
            size--;return -1;
        } else {
            int val=head.val;
            head=head.next;
            size--;
            return val;
        }
    }
    public int peek() {
        if (head==null) {
            System.out.println(">Queue is empty.");return -1;
        } else return head.val;
    }
    public void display() {
        if (head==null) {
            System.out.println(">Queue is empty.");return;
        }
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public boolean isEmpty() {
        if (head==null) return true;
        else return false;
    }
    public int size() {
        return size;
    }
}

public class LinkedListImplementation {
    public static void main(String[] args) {
        LLQueue q=new LLQueue();
        System.out.println(q.isEmpty());
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.peek());
        System.out.println(q.size());
        q.display();
        q.remove();
        q.remove();
        System.out.println(q.peek());
        System.out.println(q.size());
        q.display();
//        System.out.println(q.remove());
//        System.out.println(q.remove());
//        System.out.println(q.remove());
//        System.out.println(q.remove());
//        q.add(34);
//        q.add(21);
//        q.display();
    }
}
