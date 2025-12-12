package Tree;

import java.util.ArrayDeque;
import java.util.Queue;

public class LevelOrderTraversal {
    public static void levelOrderTraversal(Node root) {
        Queue<Node> queue=new ArrayDeque<>();
        if (root!=null) queue.add(root);
        while (!queue.isEmpty()) {
            Node temp=queue.remove();
            System.out.print(temp.val+" ");
            if (temp.left!=null) queue.add(temp.left);
            if (temp.right!=null) queue.add(temp.right);
        }
        System.out.println();
    }
    public static void main(String[] args) {
        Node root=new Node(10);
        Node a=new Node(20);
        Node b=new Node(25);
        Node c=new Node(45);
        Node d=new Node(65);
        Node e=new Node(87);
        root.left=a; root.right=b;
        a.left=c; a.right=d;
        b.left=e;
        levelOrderTraversal(root);
    }
}
