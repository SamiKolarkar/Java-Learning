package LinkedListPractice;

class SCLLImplementation {
    private Node head;
    public SCLLImplementation() {
        this.head=null;
    }
    public void insertAtHead(int data) {
        Node temp=new Node(data);
        if (head==null) {
            temp.next=temp;
            head=temp;
        } else {
            temp.next=head;
            Node x=head;
            while (x.next!=null) {
                x=x.next;
            }
            x.next=temp;
            head=temp;
        }
    }
    public void insertAtEnd(int data) {
        Node temp=new Node(data);
        if (head==null) {
            temp.next=temp;
            head=temp;
        } else {
            Node x=head;
            while (x.next!=head) {
                x=x.next;
            }
            x.next=temp;
            temp.next=head;
        }
    }
    public int size() {
        int count=0;
        Node temp=head;
        temp=temp.next;
        count++;
        while (temp!=head) {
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
        System.out.print(temp.data+" ");
        temp=temp.next;
        while (temp!=head) {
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
            System.out.println(">Invalid index");return;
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
        Node temp=head;
        while (temp.next!=head) {
            temp=temp.next;
        }
        head=head.next;
        temp.next=head;
    }
    public void deleteAtEnd() {
        if (head==null) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=head;
        while (temp.next.next!=head) {
            temp=temp.next;
        }
        temp.next=head;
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
        if (idx==0) head.data=data;
        if (idx==size()-1) {
            Node temp=head;
            while (temp.next!=head) {
                temp=temp.next;
            }
            temp.data=data;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        temp.data=data;
    }
    public int getElement(int idx) {
        if (idx==0) return head.data;
        if (idx==size()-1) {
            Node temp=head;
            while (temp.next!=head) {
                temp=temp.next;
            }
            return temp.data;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return -1;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        return temp.data;
    }
}

public class SinglyCircularLinkedList {
    public static void main(String[] args) {
        SCLLImplementation sc1=new SCLLImplementation();
        sc1.display();
        sc1.insertAtHead(10);
        sc1.display();
        sc1.insertAtEnd(20);
        sc1.display();
        sc1.insertAtIndex(1,30);
        sc1.display();
        System.out.println(sc1.getElement(1));
        sc1.setElement(2,35);
        sc1.display();
        sc1.insertAtEnd(45);
        sc1.insertAtEnd(55);
        sc1.display();
        sc1.deleteAtHead();
        sc1.display();
        sc1.deleteAtEnd();
        sc1.display();
        sc1.deleteAtIndex(1);
        sc1.display();
    }
}
