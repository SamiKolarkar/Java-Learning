package Tree;

public class SumofTreeNodes {
    public static int sum(Node root) {
        if (root == null) return 0;
        return root.val + sum(root.left) + sum(root.right);
    }
    public static void display(Node root) {
        if (root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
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
        System.out.println(root.val);
        System.out.println(root.left.val);
        System.out.println(root.right.val);
        System.out.println(root.left.left.val);
        System.out.println(root.left.right.val);
        System.out.println(root.right.left.val);
        display(root);
        System.out.println();
        System.out.println(sum(root));
    }
}
