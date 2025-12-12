package LinkedList;

class Node {
    int data;
    Node next;
    public Node(int data) {
        this.data=data;
        // this.next=null; ---------> By default 'null' , no need of writing next separately
    }
}

public class LinkedNodeClass {
    public static void printIterative(Node head) {
        while(head!=null) {
            System.out.println(head.data);
            head=head.next;
        }
    }
    public static void printRecursive(Node head) {
        if (head==null) return;
        System.out.println(head.data);
        printIterative(head.next);
    }
    public static void main(String[] args) {
        Node n1=new Node(10);// Head
        Node n2=new Node(20);
        Node n3=new Node(30);
        n1.next=n2; // -----------> Linking n1 to n2;  n1->n2
        n2.next=n3; // -----------> n1->n2->n3
        // for (Node i=n1;i!=null;i=i.next) System.out.println(i.data);
        // printIterative(n1);
        printRecursive(n1);
    }
}
