package PracticeDataStructuresImplementation;

class TreeNode {
    int data;
    TreeNode left,right;
    public TreeNode(int data) {
        this.data=data;
        this.left=null;
        this.right=null;
    }
}

public class treePractice {
    public static void preorder(TreeNode root) {
        if (root==null) return;
        System.out.print(root.data+" ");
        preorder(root.left);
        preorder(root.right);
    }
    public static void inorder(TreeNode root) {
        if (root==null) return;
        inorder(root.left);
        System.out.print(root.data+" ");
        inorder(root.right);
    }
    public static void postorder(TreeNode root) {
        if (root==null) return;
        postorder(root.left);
        postorder(root.right);
        System.out.print(root.data+" ");
    }
    public static void main(String[] args) {
        TreeNode root=new TreeNode(10);
        TreeNode a=new TreeNode(29);
        TreeNode b=new TreeNode(43);
        TreeNode c=new TreeNode(23);
        root.left=a; root.right=b;
        a.left=c;
        preorder(root);
        System.out.println();
        inorder(root);
        System.out.println();
        postorder(root);
    }
}
