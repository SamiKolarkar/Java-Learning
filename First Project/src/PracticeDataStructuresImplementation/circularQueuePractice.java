package PracticeDataStructuresImplementation;

class CircularQueue_Practice {
    int front,rear;
    private int[] arr;
    public CircularQueue_Practice(int size) {
        this.front=this.rear=-1;
        this.arr=new int[size];
    }
    public void enqueue(int ele) {
        if (front==-1 && rear==-1) {
            front++;
            arr[++rear]=ele;
        } else {
            rear=(rear+1)%arr.length;
            arr[rear]=ele;
        }
    }
    public int dequeue() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is underflow...");
            return -1;
        } else {
            int temp=arr[front];
            arr[front]=0;
            front=(front+1)%arr.length;
            return temp;
        }
    }
    public int size() {
        return rear-front;
    }
    public boolean isEmpty() {
        if (front==-1 && rear==-1) return true;
        else return false;
    }
    public boolean isFull() {
        if (rear!=-1 && (front==rear%arr.length)) return true;
        else return false;
    }
    public void display() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is empty...");
            return;
        }
        if (front<=rear) {
            System.out.println(arr[front]);
            for (int i=front+1;i!=rear;i=(i+1)%arr.length) System.out.print(arr[i]+" ");
            System.out.print(arr[rear]);
        } else {
            for (int i=front;i!=rear;i=(i+1)%arr.length) System.out.print(arr[i]+" ");
            System.out.print(arr[rear]);
        }
        System.out.println();
    }
    public int peekFront() {
        if (front==-1) {
            System.out.println(">Queue is empty...");
            return -1;
        } else return arr[front];
    }
    public int peekRear() {
        if (rear==-1) {
            System.out.println(">Queue is empty...");
            return -1;
        } else return arr[rear];
    }
}

public class circularQueuePractice {
    public static void main(String[] args) {
        CircularQueue_Practice q1=new CircularQueue_Practice(3);
        System.out.println(q1.isFull());
        q1.enqueue(19);
        q1.enqueue(12);
        q1.enqueue(23);
        q1.enqueue(13);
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
