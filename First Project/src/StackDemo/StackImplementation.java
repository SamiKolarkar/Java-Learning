package StackDemo;
import java.util.*;
public class StackImplementation {
    public static void display(Stack<Integer> temp) {
        ArrayList<Integer> arr=new ArrayList<>();
        while (!temp.isEmpty()) {
            arr.add(temp.pop());
        }
        System.out.println(arr.reversed());
    }
    public static void main(String[] args) {
        Stack<Integer> st=new Stack<>();
        System.out.println(st.isEmpty());
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        display(st);
//        System.out.println(st.isEmpty());
//        System.out.println(st);
//        System.out.println(st.peek());
//        System.out.println(st.size());
//        System.out.println(st.pop());
//        System.out.println(st.peek());
//        System.out.println(st.size());
//        while (st.size()>1) System.out.println(st.pop());
//        System.out.println(st.peek());
    }
}
