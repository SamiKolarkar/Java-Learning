package Tree;

import java.util.ArrayList;

public class PreInPost {
    static ArrayList<Integer> preorder = new ArrayList<>();
    static ArrayList<Integer> inorder = new ArrayList<>();
    static ArrayList<Integer> postorder = new ArrayList<>();

    public static void display(Node root) {
        if (root == null) return;
        System.out.print(root.val + " ");
        display(root.left);
        display(root.right);
    }

    public static void pip(Node root) {
        if (root == null) return;
        if (!preorder.contains(root.val)) preorder.add(root.val);
        pip(root.left);
        if (!inorder.contains(root.val)) inorder.add(root.val);
        pip(root.right);
        if (!postorder.contains(root.val)) postorder.add(root.val);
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
        display(root);
        System.out.println();
        pip(root);
        System.out.println(preorder);
        System.out.println(inorder);
        System.out.println(postorder);
    }
}
