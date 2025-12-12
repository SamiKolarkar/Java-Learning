package QueueDemo;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class ReverseQueueUsingStack {
    public static void main(String[] args) {
        Queue<Integer> que=new ArrayDeque<>();
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        System.out.println(que);
        Stack<Integer> st=new Stack<>();
        while (!que.isEmpty()) st.push(que.remove());
        while (!st.isEmpty()) que.add(st.pop());
        System.out.println(que);
    }
}
