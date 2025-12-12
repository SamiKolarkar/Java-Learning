package LinkedList;

class SLL { // User defined Data Structure
    Node head;
    Node tail;
    int size=0;
    void insertAtEnd(int data) {
        Node temp=new Node(data);
        if (head==null && tail==null) {
            head=tail=temp;
        } else {
            tail.next=temp;
            tail=temp;
        }
        size++;
    }
    void print() {
        if (head==null) {
            System.out.println(">Linked list is empty.");
            return;
        }
        else {
            Node temp=head;
            while (temp!=null) {
                System.out.print(temp.data+" ");
                temp=temp.next;
            }
        }
    }
    void insertAtHead(int data) {
        Node temp=new Node(data);
        if (head==null) {
            head=tail=temp;
        } else {
            temp.next=head;
            head=temp;
        }
        size++;
    }
    void insertAtIndex(int idx,int data) {
        Node temp=new Node(data);
        if (idx==0) {
            insertAtHead(data);return;
        }
        if (idx==size) {
            insertAtEnd(data);return;
        }
        if (idx>size) {
            System.out.println(">Invalid index!!!");
            return;
        }
        Node x=head;
        for (int i=0;i<idx;i++) {
            x=x.next;
        }
        temp.next=x.next;
        x.next=temp;
        size++;
    }
//    void printRecursive() {
//        RecursivePrint.print(head);
//    }
    int getElement(int idx) {
        if (idx==size-1) {
            return tail.data;
        }
        if (idx>=size && idx<0) {
            System.out.println(">Invalid index.");return -1;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        return temp.data;
    }
    void setElement(int idx,int data) {
        if (idx==0) {
            head.data=data;return;
        }
        if (idx==size-1) {
            tail.data=data;return;
        }
        if (idx>=size || idx<0) {
            System.out.println(">Invalid Index.");
            return;
        }
        Node temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        temp.data=data;
    }
    int size() {
        Node temp=head;
        int count=0;
        while (temp!=null) {
            count++;
            temp=temp.next;
        }
        return count;
    }
    void deleteAtHead() {
        if (head==null) {
            System.out.println(">Linked list is empty");return;
        }
        head=head.next;
        size--;
        return;
    }
    void deleteAtTail() {
        if (head==null) {
            System.out.println(">Linked list is empty");return;
        }
        Node temp=head;
        //for (int i=1;i<size-1;i++) temp=temp.next;
        while (temp.next.next!=null) temp=temp.next;
        temp.next=temp.next.next;
        tail=temp;
        size--;
    }
    void deleteAtIndex(int idx) {
        if (head==null) {
            System.out.println(">Linked list is empty");return;
        }
        if (idx==0) {
            deleteAtHead();return;
        }
        if (idx >= size || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        if (idx==size-1) {
            deleteAtTail();return;
        }
        Node temp=head;
        for (int i=1;i<=idx-1;i++) {
            temp=temp.next;
        }
        temp.next=temp.next.next;
        size--;
    }
}

//class RecursivePrint {
//    static void print(Node temp) {
//        if (temp==null) return;
//        System.out.print(temp.data+" ");
//        print(temp.next);
//    }
//}

public class ImplementationLL {
    public static void main(String[] args) {
        SLL l1=new SLL();
        //l1.print();
        l1.insertAtEnd(10);
        //l1.print();
        l1.insertAtHead(30);
        //l1.print();
        l1.insertAtIndex(1,40);
        //l1.print();
        l1.insertAtIndex(2,50);
        //l1.print();
        l1.insertAtIndex(0,60);
        l1.print();
        System.out.println();
        //l1.printRecursive();
        //System.out.println(l1.getElement(4));
        l1.setElement(1,15);
        //l1.deleteAtTail();
        l1.print();
        System.out.println();
        //l1.deleteAtIndex(l1.size-1);
        l1.deleteAtIndex(1);
        l1.print();
    }
}
