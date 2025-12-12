package StackDemo;

class Node {
    int data;
    Node next;
    public Node(int data) {
        this.data=data;
    }
}

class SULL {
    private int size=0;
    private Node head;
    public SULL() {
        this.head=null;
    }

    public void push(int data) {
        Node temp=new Node(data);
        temp.next=head;
        head=temp;
        size++;
    }

    public int pop() {
        if (head==null) {
            System.out.println(">Stack is underflow.");return -1;
        } else {
            int temp = head.data;
            head = head.next;
            size--;
            return temp;
        }
    }
//    public void display() {
//        if (head==null) {
//            System.out.println(">Stack is empty.");return;
//        }
//        Node temp=head;
//        while (temp!=null) {
//            System.out.println(temp.data);
//            temp = temp.next;
//        }
//    }
    public void display() {
        if (head==null) {
            System.out.println(">Stack is empty.");return;
        }
        recursiveDisplay(head);
        System.out.println();
    }
    public void recursiveDisplay(Node head) {
        if (head==null) return;
        recursiveDisplay(head.next);
        System.out.println(head.data);
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        if (head==null) return true;
        else return false;
    }

    public int peek() {
        if (head==null) {
            System.out.println(">Stack is empty.");return -1;
        }
        return head.data;
    }
}
public class LinkedListImplementation {
    public static void main(String[] args) {
        SULL s=new SULL();
        System.out.println(s.isEmpty());
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.display();
        s.pop();
        s.display();
        System.out.println(s.size());
        System.out.println(s.peek());
        System.out.println(s.isEmpty());
    }
}
