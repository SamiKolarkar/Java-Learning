package LinkedList;

public class PartitionList {
    static Node newH=null,tail=null;
    public static void insert(int val) {
        Node temp=new Node(val);
        if (newH==null) tail=newH=temp;
        else {
            tail.next=temp;
            tail=temp;
        }
    }
    public static void partition(Node head, int x) {
        Node temp=head;
        while (temp!=null) {
            if (temp.data<x) insert(temp.data);
            temp=temp.next;
        }
        temp=head;
        while (temp!=null) {
            if (temp.data >= x) insert(temp.data);
            temp=temp.next;
        }
    }
    public static void display(Node head) {
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node head=new Node(1);
        Node a=new Node(4);
        Node b=new Node(3);
        Node c=new Node(2);
        Node d=new Node(5);
        Node e=new Node(2);
        head.next=a; a.next=b; b.next=c; c.next=d; d.next=e;
        display(head);
        partition(head,3);
        display(newH);
    }
}
