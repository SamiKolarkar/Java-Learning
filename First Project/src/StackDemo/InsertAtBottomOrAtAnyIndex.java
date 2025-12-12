package StackDemo;

import java.util.Stack;

public class InsertAtBottomOrAtAnyIndex {
    static Stack<Integer> s=new Stack<>();
    public static void insertAtIndex(int data,int idx) {
        if (idx>=s.size() || idx<0) {
            System.out.println(">Invalid Index.");return;
        }
        Stack<Integer> temp=new Stack<>();
        while (s.size()>idx) temp.push(s.pop());
        System.out.println(s);
        s.push(data);
        while (temp.size()>0) s.push(temp.pop());
    }
    public static void displayReverseRecursively() {
        if (s.size()==0) return;
        int temp=s.pop();
        s.push(temp);
        System.out.println(temp);
        displayReverseRecursively();
    }
    public static void main(String[] args) {
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40);
        s.push(50);
        insertAtIndex(56,2);
        System.out.println(s);
        displayReverseRecursively();
        System.out.println(s);
    }
}
