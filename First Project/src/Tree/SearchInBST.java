package Tree;

public class SearchInBST {
    public static boolean search(Node root,int ele) {
        if (root==null) return false;
        if (root.val==ele) return true;
        else if (root.val<ele) return search(root.right,ele);
        else if (root.val>ele) return search(root.left,ele);
        return false;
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
        System.out.println(search(root,11));
    }
}
