package JavaPOE;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.Stack;

class StackOverFlowException extends Exception {
    public StackOverFlowException(String msg) {
        super(msg);
    }
}

class StackUnderFlowException extends Exception {
    public StackUnderFlowException(String msg) {
        super(msg);
    }
}

class MyStack {
    Stack<Integer> s=new Stack<>();
    public void enqueue(int a) {
        try {
            if (s.size()!=5) s.add(a);
            else throw new StackOverFlowException(">Stack is overflow!!!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
    public void dequeue() {
        try {
           if (!s.isEmpty()) s.remove(s.size()-1);
           else throw new StackUnderFlowException(">Stack is underflow!!!");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
public class Practice2 {
    public static void main(String[] args) throws InputMismatchException {
        MyStack s1=new MyStack();
        Scanner sc=new Scanner(System.in);
        int opr;
        do {
            System.out.print(">Enter the operation : \n1-Enqueue,\n2-Dequeue,\n3-Display,\n4-Exit\n");
            opr=sc.nextInt();
            switch (opr) {
                case 1:
                    System.out.print(">Enter the input : ");
                    s1.enqueue(sc.nextInt());
                    break;
                case 2:
                    s1.dequeue();
                    System.out.println(">Dequeued successfully.");
                    break;
                case 3:
                    for (int i=s1.s.size()-1;i>=0;i--) System.out.print(s1.s.get(i)+" ");
                    break;
            }
        } while(opr!=4);
    }
}
