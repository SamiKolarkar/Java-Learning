package QueueDemo;

import java.util.ArrayDeque;
import java.util.Queue;

public class RemoveElementsAtEvenIndex {
    public static void main(String[] args) {
        Queue<Integer> que=new ArrayDeque<>();
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        Queue<Integer> extraQue=new ArrayDeque<>();
        while (!que.isEmpty()) {
            que.remove();
            if (!que.isEmpty()) extraQue.add(que.remove());
        }
        while (!extraQue.isEmpty()) que.add(extraQue.remove());
        System.out.println(que);
    }
}
