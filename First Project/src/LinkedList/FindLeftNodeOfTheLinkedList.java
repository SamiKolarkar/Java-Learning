package LinkedList;

public class FindLeftNodeOfTheLinkedList {
    public static Node find(Node head) {
        Node slow=head;
        Node fast=head;
        while (fast.next!=null && fast.next.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow;
    }
    public static void main(String[] args) {
        SLL l1=new SLL();
        l1.insertAtEnd(10);
        l1.insertAtEnd(20);
        l1.insertAtEnd(30);
        l1.insertAtEnd(40);
        l1.insertAtEnd(50);
        l1.insertAtEnd(60);
        Node temp=find(l1.head);
        l1.print();
        System.out.println();
        System.out.println(temp.data);
    }
}
