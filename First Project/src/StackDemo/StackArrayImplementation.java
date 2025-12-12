package StackDemo;

class StackArray {
    private int[] arr=new int[5];
    private int top=-1;
    public void display() {
        if (top==-1) {
            System.out.println(">Stack is empty.");return;
        }
        for (int i=top;i>=0;i--) System.out.print(arr[i]+" ");
        System.out.println();
    }
    public int pop() {
        if (top==-1) {
            System.out.println(">Stack is underflow.");
            return -1;
        } else {
            int temp=arr[top];
            arr[top--]=0;
            return temp;
        }
    }
    public void push(int data) {
        if (top==4) {
            System.out.println(">Stack is overflow.");return;
        } else {
            arr[++top]=data;
        }
    }
    public int size() {
        int count=0;
        for (int i=top;i>=0;i--) count++;
        return count;
    }
    public boolean isEmpty() {
        if (top==-1) return true;
        else return false;
    }
    public boolean isFull() {
        if (top==4) return true;
        else return false;
    }
    public int peek() {
        if (top==-1) {
            System.out.println(">Stack is empty.");
            return -1;
        }
        return arr[top];
    }
}

public class StackArrayImplementation {
    public static void main(String[] args) {
        StackArray a=new StackArray();
        a.display();
        System.out.println(a.isEmpty());
        a.push(20);
        System.out.println(a.pop());
        System.out.println(a.size());
        a.push(10);
        a.push(15);
        a.push(20);
        a.display();
        System.out.println(a.size());
    }
}
