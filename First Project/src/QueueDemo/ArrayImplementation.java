package QueueDemo;

class queue {
    private int[] arr;
    private int front=-1,rear=-1;
    private int size=0;
    public queue(int capacity) {
        arr = new int[capacity];
    }
    public void add(int element) {
        if (rear==arr.length-1) {
            System.out.println(">Queue is overflow.");return;
        }
        if (front==-1 && rear==-1) {
            front++;rear++;
            arr[rear]=element;
        } else {
            arr[++rear]=element;
        }
        size++;
    }
    public int remove() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is underflow.");return -1;
        }
        if (rear==front) {
            int val=arr[front];
            front=-1; rear=-1;
            size--;
            return val;
        } else {
            size--;
            return arr[front++];
        }
    }
    public int size() {
        return size;
    }
    public boolean isEmpty() {
        if (front==-1 && rear==-1) return true;
        else return false;
    }
    public boolean isFull() {
        if (rear==arr.length-1) return true;
        else return false;
    }
    public int peek() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is empty.");return -1;
        } else return arr[front];
    }
    public void display() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is empty");return;
        }
        for (int i=front;i<=rear;i++) System.out.print(arr[i]+" ");
        System.out.println();
    }
}

public class ArrayImplementation {
    public static void main(String[] args) {
        queue q=new queue(5);
        System.out.println(q.isEmpty());
        System.out.println(q.isFull());
        q.add(10);
        q.add(20);
        q.add(30);
        q.add(40);
        q.add(50);
        q.display();
        System.out.println(q.isEmpty());
        System.out.println(q.isFull());
        System.out.println(q.peek());
        System.out.println(q.size());
        q.display();
        q.remove();
        q.remove();
        System.out.println(q.peek());
        System.out.println(q.size());
        q.display();
        q.remove();
        q.remove();
        q.remove();
        q.remove();
    }
}
