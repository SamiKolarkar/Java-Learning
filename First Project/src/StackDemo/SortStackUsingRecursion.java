package StackDemo;

import java.util.Stack;

public class SortStackUsingRecursion {
    public static void insert(Stack<Integer> st,Stack<Integer> temp,int val) {
        if (st.isEmpty() || st.peek()<=val) {
            st.push(val);
            return;
        }
        temp.push(st.pop());
        insert(st,temp,val);
        st.push(temp.pop());
    }
    public static void sort(Stack<Integer> st) {
        if (st.isEmpty()) return;
        int curr=st.pop();
        sort(st);
        if (!st.isEmpty() && curr<st.peek()) insert(st,new Stack<>(),curr);
        else st.push(curr);
    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(4);
        st.push(1);
        st.push(3);
        st.push(2);
        System.out.println(st);
        sort(st);
        System.out.println(st);
    }
}
