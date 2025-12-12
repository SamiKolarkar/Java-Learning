package PracticeDataStructuresImplementation;

class Queue_Practice {
    private int front,rear;
    private int[] arr;
    public Queue_Practice(int size) {
        front=rear=-1;
        arr=new int[size];
    }
    public void enqueue(int ele) {
        if (rear==arr.length-1) {
            System.out.println(">Queue is Overflow...");
            return;
        } else if (front==-1 && rear==-1) {
            front++;
        }
        arr[++rear]=ele;
    }
    public int dequeue() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else if (front==rear) {
            int temp=arr[front];
            arr[front]=0;
            front=rear=-1;
            return temp;
        } else {
            int temp=arr[front];
            arr[front++]=0;
            return temp;
        }
    }
    public int peekRear() {
        if (rear==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else {
            return arr[rear];
        }
    }
    public int peekFront() {
        if (front==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else {
            return arr[front];
        }
    }
    public int size() {
        return rear;
    }
    public boolean isEmpty() {
        if (rear==-1) return true;
        else return false;
    }
    public boolean isFull() {
        if (front==0 && rear==arr.length-1) return true;
        else return false;
    }
    public void display() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is empty...");
            return;
        }
        for (int i=front;i<=rear;i++) System.out.print(arr[i]+" ");
        System.out.println();
    }
}

public class queuePractice {
    public static void main(String[] args) {
        Queue_Practice q1=new Queue_Practice(3);
        System.out.println(q1.isEmpty());
        System.out.println(q1.isFull());
        q1.enqueue(19);
        q1.enqueue(12);
        q1.enqueue(23);
        System.out.println(q1.isEmpty());
        System.out.println(q1.isFull());
        q1.display();
        System.out.println(q1.peekFront());
        System.out.println(q1.peekRear());
        q1.dequeue();
        q1.dequeue();
        q1.dequeue();
        System.out.println(q1.isEmpty());
        System.out.println(q1.isFull());
    }
}
