package LinkedListPractice;

class dNode {
    dNode prev;
    int data;
    dNode next;
    public dNode(int data) {
        this.data=data;
    }
}
class DLLImplementation {
    private dNode head;
    public DLLImplementation() {
        this.head=null;
    }
    public void insertAtHead(int data) {
        dNode temp=new dNode(data);
        if (head==null) {
            head=temp;
        } else {
            temp.next=head;
            head.prev=temp;
            head=temp;
        }
    }
    public void insertAtEnd(int data) {
        dNode temp=new dNode(data);
        if (head==null) {
            head=temp;
        } else {
            dNode x=head;
            while (x.next!=null) x=x.next;
            x.next=temp;
            temp.prev=x;
            temp.next=null;
        }
    }
    public int size() {
        int count=0;
        dNode temp=head;
        while (temp!=null) {
            temp= temp.next;
            count++;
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
        dNode temp=new dNode(data);
        dNode x=head;
        for (int i=1;i<=idx-1;i++) {
            x=x.next;
        }
        dNode y=x.next;
        x.next=temp; temp.prev=x;
        temp.next=y; y.prev=temp;
    }
    public int getElement(int idx) {
        if (idx==0) return head.data;
        if (idx==size()-1) {
            dNode temp=head;
            while (temp.next!=null) {
                temp=temp.next;
            }
            return temp.data;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return -1;
        }
        dNode temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        return temp.data;
    }
    public void setElement(int idx,int data) {
        if (idx==0) {
            head.data=data;return;
        }
        if (idx==size()-1) {
            dNode temp=head;
            while (temp.next!=null) {
                temp=temp.next;
            }
            temp.data=data;
        }
        if (idx>=size() || idx<0) {
            System.out.println(">Invalid index.");return;
        }
        dNode temp=head;
        for (int i=1;i<=idx;i++) {
            temp=temp.next;
        }
        temp.data=data;
    }
    public void display() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        dNode temp=head;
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
    }
    public void deleteAtEnd() {
        if (head==null) {
            System.out.println(">Linked list is empty.");return;
        }
        dNode temp=head;
        while (temp.next.next!=null) {
            temp=temp.next;
        }
        temp.next=null;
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
        dNode temp=head;
        for (int i=1;i<=idx-1;i++) {
            temp=temp.next;
        }
        temp.next=temp.next.next;
        temp=temp.next;
        temp.prev=temp.prev.prev;
    }

}
public class DoublyLinkedListPractice {
    public static void main(String[] args) {

    }
}
