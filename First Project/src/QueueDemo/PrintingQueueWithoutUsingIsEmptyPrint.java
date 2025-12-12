package QueueDemo;

import java.util.ArrayDeque;
import java.util.Queue;

public class PrintingQueueWithoutUsingIsEmptyPrint {
    public static void print(Queue<Integer> que) {
        Queue<Integer> extraQue=new ArrayDeque<>();
        while (que.size()>0) {
            System.out.print(que.peek()+" ");
            extraQue.add(que.remove());
        }
        System.out.println();
        while (extraQue.size()>0) que.add(extraQue.remove());
    }
    public static void main(String[] args) {
        Queue<Integer> que=new ArrayDeque<>();
        que.add(10);
        que.add(20);
        que.add(30);
        que.add(40);
        que.add(50);
        print(que);
    }
}
