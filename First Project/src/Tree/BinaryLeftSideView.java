package Tree;

import java.util.ArrayList;

public class BinaryLeftSideView {
    public static int height(Node root) {
        if (root==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public static void dfs(Node root, int level, ArrayList<Integer> arr) {
        if (root==null) return;
        arr.set(level,root.val);
        dfs(root.right,level+1,arr);
        dfs(root.left,level+1,arr);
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
        int n=height(root);
        ArrayList<Integer> arr=new ArrayList<>();
        for (int i=0;i<n;i++) arr.add(0);
        dfs(root,0,arr);
        System.out.println(arr);
    }
}
