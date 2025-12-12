package Tree;

public class NodeWithMaxValue {
    public static void display(Node root) {
        if (root==null) return;
        System.out.print(root.val+" ");
        display(root.left);
        display(root.right);
    }
    public static int max(Node root) {
        if (root == null) return Integer.MIN_VALUE;
        int leftMax = max(root.left) , rightMax = max(root.right);
        int subtreesMax = Math.max(leftMax , rightMax);
        return Math.max(root.val,subtreesMax);
    }
    public static int min(Node root) {
        if (root == null) return Integer.MAX_VALUE;
        int leftMin = min(root.left) , rightMin = min(root.right);
        int subtreesMin = Math.min(leftMin , rightMin);
        return Math.min(root.val,subtreesMin);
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
        System.out.println(max(root));
        System.out.println(min(root));
    }
}
