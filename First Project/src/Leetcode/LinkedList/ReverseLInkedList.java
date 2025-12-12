package Leetcode.LinkedList;

public class ReverseLInkedList {
//    public static void reverse(ListNode head) {
//        ListNode c=head,p=null,n=head;
//        while (c!=null) {
//            n=c.next;
//            c.next=p;
//            p=c;
//            c=n;
//        }
//    }

//    public static ListNode reverse(ListNode head) {
//        if (head==null || head.next==null) return head;
//        ListNode n=head.next;
//        ListNode newHead=reverse(head.next);
//        n.next=head;
//        return newHead;
//    }
    public static void main(String[] args) {
        ListNode head=new ListNode(10);
        ListNode a=new ListNode(20);
        ListNode b=new ListNode(30);
        ListNode c=new ListNode(40);
        ListNode d=new ListNode(50);
        ListNode f=new ListNode(60);
        head.next=a; a.next=b; b.next=c; c.next=d; d.next=f;
        //reverse(head);
    }
}
