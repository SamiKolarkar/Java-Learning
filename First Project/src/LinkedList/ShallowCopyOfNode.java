package LinkedList;

public class ShallowCopyOfNode {
    public static void main(String[] args) {
        Node a=new Node(10);
        System.out.println(a.data);
        Node temp=a;
        // Node temp=new Node(a.data);
        System.out.println(temp.data);
        temp.data=20;
        System.out.println(a.data);
        Node b=new Node(20);
        a.next=b;
        System.out.println(a.next+" "+b);
        System.out.println(a.next+" "+b);
    }
}
