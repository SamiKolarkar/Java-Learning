package LinkedListPractice;

class Node {
    int data;
    Node next;
    public Node(int data) {
        this.data=data;
    }
}

class LLImplementation {
    private Node head;
    public LLImplementation() {
        this.head=null;
    }
    public void insertAtHead(int data) {
        Node temp=new Node(data);
        if (head==null) {
            head=temp;
        } else {
            temp.next=head;
            head=temp;
        }
    }
    public void insertAtEnd(int data) {
        Node temp=new Node(data);
        if (head==null) {
            head=temp;
        } else {
            Node x=head;
            while (x.next!=null) x=x.next;
            x.next=temp;
        }
    }
    public int size() {
        int count=0;
        Node temp=head;
        while (temp!=null) {
            temp=temp.next;
            count++;
        }
        return count;
    }
    public void display() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        Node temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public void insertAtIndex(int idx,int data) {
        if (idx==0) {
            insertAtHead(data);return;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=new Node(data);
        Node x=head;
        for (int i=1;i<=idx-1;i++) {
            x=x.next;
        }
        temp.next=x.next;
        x.next=temp;
    }
    public void deleteAtHead() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        head=head.next;
    }
    public void deleteAtEnd() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        Node temp=head;
        while (temp.next.next!=null) {
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    public void deleteAtIndex(int idx) {
        if (idx==0) {
            deleteAtHead();return;
        }
        if (idx==size()-1) {
            deleteAtEnd();return;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=head;
        for (int i=1;i<=idx-1;i++) {
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
    public void setElement(int idx,int data) {
        if (idx==0) {
            head.data=data;return;
        }
        if (idx==size()-1) {
            Node temp=head;
            while (temp.next!=null) temp=temp.next;
            temp.data=data;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) temp=temp.next;
        temp.data=data;
    }
    public int getElement(int idx) {
        if (idx==0) return head.data;
        if (idx==size()-1) {
            Node temp=head;
            while (temp.next!=null) temp=temp.next;
            return temp.data;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return -1;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) temp=temp.next;
        return temp.data;
    }
}
public class LinkedList {
    public static void main(String[] args) {
        LLImplementation l1=new LLImplementation();
        l1.display();
        l1.insertAtHead(10);
        l1.display();
        l1.insertAtEnd(20);
        l1.display();
        l1.insertAtIndex(1,30);
        l1.display();
        System.out.println(l1.getElement(1));
        l1.setElement(1,25);
        l1.display();
        l1.deleteAtHead();
        l1.display();
        l1.deleteAtEnd();
        l1.display();
        l1.insertAtEnd(45);
        l1.insertAtEnd(55);
        l1.insertAtEnd(35);
        l1.display();
        l1.deleteAtIndex(1);
        l1.display();
    }
}
