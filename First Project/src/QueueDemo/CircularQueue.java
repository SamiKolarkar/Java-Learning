package QueueDemo;

class cQueue {
    private int[] arr;
    private int front=-1,rear=-1;
    private int size=0;
    public cQueue(int capacity) {
        this.arr=new int[capacity];
    }
    public boolean isEmpty() {
        if (size==0) return true;
        else return false;
    }
    public void add(int element) {
        if (front==(rear+1)%arr.length) {
            System.out.println(">Queue is overflow.");return;
        }
        if (front==-1  && rear==-1) {
            front=0; rear=0;
            arr[rear]=element;
        } else {
            rear=(rear+1)%arr.length;
            arr[rear]=element;
        }
        size++;
    }
    public int remove() {
        if ((front==-1 && rear==-1) || size==0) {
            System.out.println(">Queue is underflow.");return -1;
        }
        if (front==rear) {

            int val=arr[front];
            front=-1; rear=-1;
            size--;
            return val;
        } else {
            int val=arr[front];
            front=(front+1)%arr.length;
            size--;
            return val;
        }
    }
    public int peek() {
        if (front==-1 && rear==-1) {
            System.out.println(">Queue is empty.");return -1;
        }
        return arr[front];
    }
    public void display() {
        if ((front==-1 && rear==-1) || size==0) {
            System.out.println(">Queue is empty.");return;
        }
        for (int i=front;i!=rear;i=(i+1)%arr.length)
            System.out.print(arr[i]+" ");
        System.out.print(arr[rear]);
        System.out.println();
    }
}

public class CircularQueue {
    public static void main(String[] args) {
        cQueue cq=new cQueue(5);
        System.out.println(cq.isEmpty());
        cq.add(10);
        cq.add(20);
        cq.add(30);
        cq.add(40);
        cq.add(50);
        cq.display();
        System.out.println(cq.remove());
        System.out.println(cq.remove());
        cq.display();
        System.out.println(cq.peek());
        System.out.println(cq.isEmpty());
        cq.remove();
        cq.remove();
        cq.remove();
        cq.display();
    }
}
