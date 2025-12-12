package QueueDemo;

class dNode {
    dNode prev;
    int val;
    dNode next;
    public dNode(int val) {
        this.val = val;
    }
}

class

deque {
    private dNode front,rear;
    private int size=0;
    public deque() {
        this.front=null;
        this.rear=null;
    }
    public boolean isEmpty() {
        if (front==null) return true;
        else return false;
    }
    public int size() {
        return size;
    }
    public void insertAtFront(int element) {
        dNode temp=new dNode(element);
        if (front==null) {
            front=rear=temp;
        } else {
            temp.next=front;
            front.prev=temp;
            front=temp;
            temp.prev=null;
        }
        size++;
    }
    public void insertAtRear(int element) {
        dNode temp=new dNode(element);
        if (rear==null) {
            front=rear=temp;
        } else {
            rear.next=temp;
            temp.prev=rear;
            rear=temp;
        }
        size++;
    }
    public int deleteAtFront() {
        if (front==null) {
            System.out.println(">Dequeue is underflow.");return -1;
        }
        if (front==rear) {
            int val=front.val;
            front=rear=null;
            size--;
            return val;
        } else {
            int val=front.val;
            front=front.next;
            size--;
            return val;
        }
    }
    public int deleteAtRear() {
        if (rear==null) {
            System.out.println(">Dequeue is empty.");return -1;
        }
        if (rear==front) {
            int val=rear.val;
            rear=front=null;
            size--;
            return val;
        } else {
            int val=rear.val;
            rear=rear.prev;
            rear.next=null;
            size--;
            return val;
        }
    }
    public int getFront() {
        if (front==null) {
            System.out.println(">Dequeue is empty.");
            return -1;
        }
        return front.val;
    }
    public int getRear() {
        if (rear==null) {
            System.out.println(">Dequeue is empty.");return -1;
        }
        return rear.val;
    }
    public void display() {
        if (front==null) {
            System.out.println(">Dequeue is empty.");return;
        }
        dNode temp=front;
        while (temp!=null) {
            System.out.print(temp.val+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class DequeImplementation {
    public static void main(String[] args) {
        deque q=new deque();
        System.out.println(q.isEmpty());
        q.insertAtFront(10);
        q.insertAtRear(20);
        q.insertAtFront(30);
        q.insertAtRear(40);
        q.insertAtRear(50);
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.getRear());
        System.out.println(q.size());
        q.display();
        q.deleteAtFront();
        q.deleteAtRear();
        System.out.println(q.getFront());
        System.out.println(q.size());
        q.display();
    }
}