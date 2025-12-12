package DoublyLinkedList;

class DoublyLinkedList {
    private Node head,tail;
    int size=0;
    public DoublyLinkedList() {
        this.head=null;
        this.tail=null;
    }
    public void insertAtHead(int data) {
        Node temp=new Node(data);
        if (head==null) {
            head=tail=temp;
        } else {
            temp.next=head;
            head.prev=temp;
            head=temp;
        }
        size++;
    }
    public void insertAtEnd(int data) {
        Node temp=new Node(data);
        if (head==null) {
            head=tail=temp;
        } else {
            tail.next=temp;
            temp.prev=tail;
            tail=temp;
        }
        size++;
    }
    public void insertAtIndex(int idx,int data) {
        if (idx==0) {
            insertAtHead(data);return;
        }
        if (idx>=size || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=new Node(data);
        Node x=head;
        for (int i=1;i<=idx-1;i++) {
            x=x.next;
        }
        Node y=x.next;
        x.next=temp; temp.prev=x;
        temp.next=y; y.prev=temp;
        size++;
    }
    public void display() {
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public void deleteAtHead() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        head=head.next;
        head.prev=null;
        size--;
    }
    public void deleteAtEnd() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        tail=tail.prev;
        tail.next=null;
        size--;
    }
    public int getElement(int idx) {
        if (idx==0) return head.data;
        if (idx==size-1) return tail.data;
        if (idx>=size || idx<0) {
            System.out.println(">Invalid index.");return -1;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        return temp.data;
    }
    public void setElement(int idx,int data) {
        if (idx==0) {
            head.data=data;return;
        }
        if (idx==size-1) {
            tail.data=data;return;
        }
        if (idx>=size || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        temp.data=data;
    }
    public void deleteAtIndex(int idx) {
        if (idx==0) {
            deleteAtHead();return;
        }
        if (idx==size-1) {
            deleteAtEnd();return;
        }
        if (idx>=size || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=head;
        for (int i=1;i<=idx-1;i++) temp=temp.next;
        temp.next=temp.next.next;
        temp=temp.next;
        temp.prev=temp.prev.prev;
        size--;
    }
}
public class DLLImplementation {
    public static void main(String[] args) {
        DoublyLinkedList d1=new DoublyLinkedList();
        d1.insertAtHead(10);
        d1.insertAtEnd(20);
        d1.display();
        d1.insertAtIndex(d1.size-1,50);
        d1.display();
        d1.insertAtIndex(1,15);
        d1.display();
        System.out.println(d1.getElement(2));
        d1.setElement(1,20);
        d1.insertAtEnd(40);
        d1.insertAtEnd(25);
        d1.display();
        d1.deleteAtHead();
        d1.display();
        d1.deleteAtEnd();
        d1.display();
        d1.deleteAtIndex(1);
        d1.display();
        d1.deleteAtHead();
        d1.deleteAtHead();
        d1.deleteAtHead();
        d1.display();
    }
}
