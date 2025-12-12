package QueueDemo;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class ReverseFirstkElementsOfTheStack {
    public static void main(String[] args) {
        Queue<Integer> queue=new ArrayDeque<>();
        queue.add(10); queue.add(20); queue.add(30); queue.add(40); queue.add(50);
        int k=3,size=queue.size();
        System.out.println(queue);
//        Stack<Integer> st=new Stack<>();
//        int i=1,size=queue.size();
//        while (i<=size) {
//            if (i>k) queue.add(queue.remove());
//            else {
//                st.push(queue.remove());
//                if (i==k) {
//                    while (!st.isEmpty()) queue.add(st.pop());
//                }
//            }
//            i++;
//        }
        System.out.println(queue);
    }
}
