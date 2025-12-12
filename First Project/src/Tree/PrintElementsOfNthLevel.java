package Tree;

public class PrintElementsOfNthLevel {
    public static void nthLevelPrinting(Node root,int level,int n) {
        if (root==null) return;
        if (level==n) System.out.print(root.val+" ");
        nthLevelPrinting(root.left,level+1,n);
        nthLevelPrinting(root.right,level+1,n);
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
        nthLevelPrinting(root,0,4);
    }
}
