package DoublyLinkedList;

public class ReverseDoublyLinkedList {
    static Node head;
    public static void reverseDLL() {
        if (head==null) return;
        while (head.next!=null) {
            Node temp=head.next;
            head.next=head.prev;
            head.prev=temp;
            head=head.prev;
        }
        head.next=head.prev;
        head.prev=null;
    }
    public static void display() {
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        head=new Node(10);
        Node l1=new Node(20);
        head.next=l1;
        Node l2=new Node(40);
        l1.next=l2;
//        Node l3=new Node(50);
//        l2.next=l3;
       // display();
        reverseDLL();
        display();
    }
}
