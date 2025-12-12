package PracticeDataStructuresImplementation;

class Stack_Practice {
    private int top;
    private int[] arr;
    public Stack_Practice(int size) {
        top=-1;
        arr=new int[size];
    }
    public void push(int ele) {
        if (top==arr.length-1) {
            System.out.println(">Stack Overflow...");
            return;
        } else {
            arr[++top]=ele;
        }
    }
    public boolean isEmpty() {
        if (top==-1) return true;
        else return false;
    }
    public boolean isFull() {
        if (top==arr.length) return true;
        else return false;
    }
    public void display() {
        if (top==-1) {
            System.out.println(">Stack is Empty...");
            return;
        }
        for (int i=0;i<=top;i++) {
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public int pop() {
        if (top==-1) {
            System.out.println(">Stack is underflow...");
            return -1;
        } else return arr[top--];
    }
    public int size() {
        return top-1;
    }
}

public class stackPractice {
    public static void main(String[] args) {
        Stack_Practice s1=new Stack_Practice(2);
        s1.push(12);
        s1.display();
        s1.push(23);
        s1.display();
        s1.push(43);
        s1.pop();
        System.out.println(s1.isFull());
        System.out.println(s1.isEmpty());
        s1.display();
    }
}
