package Tree;

public class MaximumAndMinimumInBST {
    public static int minimum(Node root) {
        if (root.left==null) return root.val;
        return minimum(root.left);
    }
    public static int maximum(Node root) {
        if (root.right==null) return root.val;
        return maximum(root.right);
    }
    public static void main(String[] args) {
        Node root=new Node(10);
        Node a=new Node(8);
        Node b=new Node(12);
        Node c=new Node(4);
        Node d=new Node(9);
        Node e=new Node(11);
        root.left=a; root.right=b;
        a.left=c; a.right=d;
        b.left=e;
        System.out.println(minimum(root));
        System.out.println(maximum(root));
    }
}
