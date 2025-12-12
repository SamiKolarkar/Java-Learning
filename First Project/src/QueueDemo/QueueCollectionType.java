package QueueDemo;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueueCollectionType {
    public static void main(String[] args) {
        Queue<Integer> que=new ArrayDeque<>();
        System.out.println(que.isEmpty());
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        System.out.println(que);
        System.out.println(que.isEmpty());
        que.remove();
        que.remove();
        que.poll();
        System.out.println(que);
        System.out.println(que.size());
        System.out.println(que.peek());
    }
}
