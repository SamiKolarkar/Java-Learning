package DoublyLinkedList;

class Node {
    Node prev;
    int data;
    Node next;
    public Node(int data) {
        this.data=data;
    }
}

public class DoublyLinkedListImplementation {
    public static void print(Node head) {
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void printReverse(Node tail) {
        Node temp=tail;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.prev;
        }
        System.out.println();
    }
    public static void printLL(Node node) {
        Node temp=node;
        while (temp.prev!=null) {
            temp=temp.prev;
        }
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node a=new Node(10);
        Node b=new Node(20);
        Node c=new Node(30);
        Node d=new Node(40);
        Node e=new Node(50);
        Node f=new Node(60);
        a.next=b; b.prev=a;
        b.next=c; c.prev=b;
        c.next=d; d.prev=c;
        d.next=e; e.prev=d;
        e.next=f; f.prev=e;
        print(a);
        printReverse(f);
        printLL(b);
    }
}
