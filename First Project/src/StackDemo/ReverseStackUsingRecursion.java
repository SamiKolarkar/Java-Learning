package StackDemo;

import java.util.Stack;

public class ReverseStackUsingRecursion {
    public static void helper(Stack<Integer> st,int val) {
        if (st.isEmpty()) {
            st.push(val);
            return;
        }
        int curr=st.pop();
        helper(st,val);
        st.push(curr);
    }
    public static void reverse(Stack<Integer> st) {
        if (st.isEmpty()) return;
        int curr=st.pop();
        reverse(st);
        helper(st,curr);
    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
    }
}
