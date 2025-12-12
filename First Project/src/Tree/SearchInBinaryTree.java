package Tree;

public class SearchInBinaryTree {
    public static boolean search(Node root,int val) {
        if (root==null) return false;
        boolean check=search(root.left,val);
        if (!check) check=check || search(root.right,val);
        return (val==root.val) || check;
    }
    public static void main(String[] args) {
        Node root=new Node(10);
        Node a=new Node(20);
        Node b=new Node(30);
        Node c=new Node(40);
        Node d=new Node(50);
        Node e=new Node(60);
        root.left=a; root.right=b;
        a.left=c;
        b.left=d; b.right=e;
        System.out.println(search(root,10));
    }
}
