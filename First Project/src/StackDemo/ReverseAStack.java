package StackDemo;

import java.util.Stack;

public class ReverseAStack {
    public static void main(String[] args) {
        Stack<Integer> s1=new Stack<>();
        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        System.out.println(s1);
        int[] arr=new int[s1.size()];
        for (int i=0;i<arr.length;i++) arr[i]=s1.pop();
        for (int i=0;i<arr.length;i++) s1.push(arr[i]);
        System.out.println(s1);
    }
}
