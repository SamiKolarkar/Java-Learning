package Tree;

public class HeightOfBinaryTree {
    public static void display(Node root) {
        if (root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
    public static int height(Node root) {
        if (root==null) return 0;
        return 1+Math.max(height(root.left),height(root.right));
    }
    public static void main(String[] args) {
        Node root = new Node(10);
        Node a = new Node(20);
        Node b = new Node(25);
        Node c = new Node(45);
        Node d = new Node(65);
        Node e = new Node(87);
        Node f = new Node(95);
        root.left = a;
        root.right = b;
        a.left = c;
        a.right = d;
        d.left = f;
        b.left = e;
        display(root);
        System.out.println();
        System.out.println(height(root));
    }
}
