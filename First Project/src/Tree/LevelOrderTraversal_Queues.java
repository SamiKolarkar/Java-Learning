package Tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class LevelOrderTraversal_Queues {
    public static class Pair {
        Node node;
        int level;
        public Pair(Node node,int level) {
            this.node=node;
            this.level=level;
        }
    }
    static ArrayList<List<Integer>> result=new ArrayList<>();
    public static int height(Node root) {
        if (root==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public static void levelOrderTraversal(Node root) {
        Queue<Pair> queue = new ArrayDeque<>();
        if (root != null) queue.add(new Pair(root, 0));
        int prevLevel = 0;
        while (!queue.isEmpty()) {
            Pair temp = queue.remove();
            if (prevLevel < temp.level) prevLevel++;
            result.get(temp.level).add(temp.node.val);
            if (temp.node.left != null) queue.add(new Pair(temp.node.left, prevLevel + 1));
            if (temp.node.right != null) queue.add(new Pair(temp.node.right, prevLevel + 1));
        }
    }
    public static void main(String[] args) {
        Node root = new Node(10);
        Node a = new Node(20);
        Node b = new Node(25);
        Node c = new Node(45);
        Node d = new Node(65);
        Node e = new Node(87);
        root.left = a;
        root.right = b;
        a.left = c;
        a.right = d;
        b.left = e;
        for (int i=0;i<height(root);i++) result.add(new ArrayList<>());
        levelOrderTraversal(root);
        System.out.println(result);
    }
}
