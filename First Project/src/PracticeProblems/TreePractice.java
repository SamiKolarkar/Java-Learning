package PracticeProblems;

import java.util.ArrayDeque;
import java.util.Queue;

class Node {
    Node left;
    int val;
    Node right;
    public Node(int val) {
        this.val=val;
    }
}

class Pair {
    Node node;
    int level;
    public Pair(Node node,int level) {
        this.node=node;
        this.level=level;
    }
}

public class TreePractice {
    public static void main(String[] args) {
        Node root = new Node(10);
        Node a = new Node(20);
        Node b = new Node(25);
        Node c = new Node(45);
        Node d = new Node(65);
        Node e = new Node(87);
        root.left = a; root.right = b;
        a.left = c; a.right = d;
        b.left = e;
        Queue<Pair> queue=new ArrayDeque<>();
        int level=0;
        if (root!=null) queue.add(new Pair(root,0));
        while (!queue.isEmpty()) {
            Pair temp=queue.remove();
            if (level<temp.level) {
                level++;
                System.out.println();
            }
            System.out.print(temp.node.val+" ");
            if (temp.node.left!=null) queue.add(new Pair(temp.node.left,temp.level+1));
            if (temp.node.right!=null) queue.add(new Pair(temp.node.right,temp.level+1));
        }
    }
}
