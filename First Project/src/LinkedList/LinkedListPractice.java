package LinkedList;
class Node1 {
    int data;
    Node1 next;
    public Node1(int data) {
        this.data=data;
        this.next=null;
    }
}
class SLLPractice {
    private Node1 head;
    public SLLPractice() {
        this.head=null;
    }
    public void insertAtHead(int data) {
        Node1 temp=new Node1(data);
        if (head==null) {
            head=temp;
        } else {
            temp.next=head;
            head=temp;
        }
    }
    public void insertAtEnd(int data) {
        Node1 temp=new Node1(data);
        if (head==null) {
            head=temp;
        } else {
            Node1 x=head;
            while (x.next!=null) x=x.next;
            x.next=temp;
            temp.next=null;
        }
    }
    public int size() {
        int count=0;
        Node1 temp=head;
        while (temp!=null) {
            count++;
            temp=temp.next;
        }
        return count;
    }
    public void insertAtIndex(int idx,int data) {
        if (idx==0) {
            insertAtHead(data);return;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node1 temp=new Node1(data);
        Node1 x=head;
        for (int i=1;i<=idx-1;i++) x=x.next;
        temp.next=x.next;
        x.next=temp;
    }
    public void display() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        Node1 temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
    public int getElement(int idx) {
        if (idx==0) {
            return head.data;
        }
        if (idx==size()-1) {
            Node1 temp=head;
            while (temp.next!=null) {
                temp=temp.next;
            }
            return temp.data;
        }
        if (idx>=size() || idx<0) {
            return -1;
        }
        Node1 temp=head;
        for (int i=1;i<=idx;i++) temp=temp.next;
        return temp.data;
    }
    public void setElement(int idx,int data) {
        if (idx==0) {
            head.data=data;return;
        }
        if (idx==size()-1) {
            Node1 temp=head;
            while (temp.next!=null) {
                temp=temp.next;
            }
            temp.data=data;
            return;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        Node1 temp=head;
        for (int i=1;i<=idx;i++) temp=temp.next;
        temp.data=data;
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
        Node1 temp=head;
        for (int i=1;i<size()-1;i++) temp=temp.next;
        temp.next=temp.next.next;
    }
    public void deleteAtIndex(int idx) {
        if (head == null) {
            System.out.println(">Linked list is empty.");
            return;
        }
        if (idx == 0) {
            deleteAtHead();
            return;
        }
        if (idx == size() - 1) {
            deleteAtEnd();
            return;
        }
        if (idx >= size() || idx < 0) {
            System.out.println(">Invalid index.");
            return;
        }
        Node1 temp=head;
        for (int i=1;i<idx-1;i++) {
            temp=temp.next;
        }
        temp.next=temp.next.next;
    }
}
public class LinkedListPractice{
    public static void main(String[] args) {
        SLLPractice l1=new SLLPractice();
        l1.insertAtHead(10);
        l1.display();
        l1.insertAtEnd(20);
        l1.display();
        l1.insertAtIndex(1,30);
        l1.display();
        System.out.println(l1.getElement(2));
        l1.setElement(2,15);
        l1.display();
        l1.deleteAtHead();
        l1.display();
        l1.deleteAtIndex(1);
        l1.display();
        l1.insertAtHead(45);
        l1.insertAtHead(55);
        l1.display();
        l1.deleteAtEnd();
        l1.display();
    }
}