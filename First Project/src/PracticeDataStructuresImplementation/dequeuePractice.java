package PracticeDataStructuresImplementation;

class Dequeue_Practice {
    int front,rear;
    private int[] arr;
    public Dequeue_Practice(int size) {
        front=rear=-1;
        arr=new int[size];
    }
    public void enqueueAtRear(int ele) {
        if (front==-1 && rear==-1) {
            front++;
        } else if (rear==arr.length-1) {
            System.out.println(">Queue is Overflow...");
            return;
        }
        arr[++rear]=ele;
    }
    public void enqueueAtFront(int ele) {
        if (front==-1 && rear==-1) {
            rear++;
            front++;
        } else if (front==0 && rear==arr.length) {
            System.out.println(">Queue is Overflow...");
            return;
        }
        arr[front--]=ele;
    }
    public int dequeueAtFront() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else if (front==-1) {
            int temp=arr[++front];
            arr[front++]=0;
            return temp;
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
    public int dequeueAtRear() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else if (front==rear) {
            int temp=arr[front];
            arr[front]=0;
            front=rear=-1;
            return temp;
        } else {
            int temp=arr[rear];
            arr[rear--]=0;
            return temp;
        }
    }
    public int peekRear() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else {
            return arr[rear];
        }
    }
    public int peekFront() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else if (front==-1) {
            return arr[front+1];
        } else {
            return arr[front];
        }
    }
    public int size() {
        return rear-front;
    }
    public boolean isEmpty() {
        if (rear==-1) return true;
        else return false;
    }
    public boolean isFull() {
        if ((front==0 || front==-1) && rear==arr.length-1) return true;
        else return false;
    }
    public void display() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is empty...");
            return;
        } else if (front==-1 && rear!=-1) {
            for (int i=front+1;i<=rear;i++) System.out.print(arr[i]+" ");
            System.out.println();
        } else {
            for (int i=front;i<=rear;i++) System.out.print(arr[i]+" ");
            System.out.println();
        }
    }
}

public class dequeuePractice {
    public static void main(String[] args) {
        Dequeue_Practice q1=new Dequeue_Practice(3);
        System.out.println(q1.isEmpty());
        System.out.println(q1.isFull());
        q1.enqueueAtFront(19);
        q1.enqueueAtRear(12);
        q1.enqueueAtRear(23);
        System.out.println(q1.front+" "+q1.rear);
        System.out.println(q1.isEmpty());
        System.out.println(q1.isFull());
        q1.display();
        System.out.println(q1.peekFront());
        System.out.println(q1.peekRear());
        q1.dequeueAtFront();
        q1.dequeueAtFront();
        q1.dequeueAtRear();
        System.out.println(q1.isEmpty());
        System.out.println(q1.isFull());
        q1.display();
    }
}
