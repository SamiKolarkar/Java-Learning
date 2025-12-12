package Tree;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Stack;

public class IterativeTraversal {
    public static void preOrderTraversalIterative(Node root) {
        Stack<Node> st=new Stack<>();
        if (root!=null) st.push(root);
        while (!st.isEmpty()) {
            Node temp=st.pop();
            System.out.print(temp.val+" ");
            if (temp.right!=null) st.push(temp.right);
            if (temp.left!=null) st.push(temp.left);
        }
        System.out.println();
    }
    public static void postOrderTraversalIterative(Node root) {
        Stack<Node> st=new Stack<>();
        ArrayList<Integer> arr=new ArrayList<>();
        if (root!=null) st.push(root);
        while (!st.isEmpty()) {
            Node temp=st.pop();
            arr.add(temp.val);
            if (temp.left!=null) st.push(temp.left);
            if (temp.right!=null) st.push(temp.right);
        }
        Collections.reverse(arr);
        for (int ele:arr) System.out.print(ele+" ");
        System.out.println();
    }
    public static void inOrderTraversalRecursive(Node root) {
        Stack<Node> st=new Stack<>();
        Node temp=root;
        while (true) {
            if (temp!=null) {
                st.push(temp);
                temp=temp.left;
            } else {
                if (st.isEmpty()) {
                    System.out.println();return;
                }
                Node t=st.pop();
                System.out.print(t.val+" ");
                temp=t.right;
            }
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
        preOrderTraversalIterative(root);
        inOrderTraversalRecursive(root);
        postOrderTraversalIterative(root);
    }
}
