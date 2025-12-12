package StackDemo;

import java.util.Stack;

public class CopyStackInSameOrder {
    public static void main(String[] args) {
        Stack<Integer> s1=new Stack<>();
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        Stack<Integer> s2=new Stack<>();
        Stack<Integer> temp=new Stack<>();
        while (!s1.isEmpty()) temp.push(s1.pop());
        while (!temp.isEmpty()) s2.push(temp.pop());
        System.out.println(s2);
        temp=null;
    }
}
