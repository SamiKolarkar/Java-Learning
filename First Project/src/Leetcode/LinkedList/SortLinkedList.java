package Leetcode.LinkedList;

public class SortLinkedList {
    public static ListNode merge(ListNode list1,ListNode list2) {
        ListNode dummy=new ListNode(-1);
        ListNode t=dummy,t1=list1,t2=list2;
        while (t1!=null && t2!=null) {
            if (t1.data<=t2.data) {
                t.next=t1;
                t1=t1.next;
            } else {
                t.next=t2;
                t2=t2.next;
            }
            t=t.next;
        }
        if (t1!=null) t.next=t1;
        if (t2!=null) t.next=t2;
        return dummy.next;
    }
    public static ListNode mergeSort(ListNode head) {
        if (head==null || head.next==null) return head;
        ListNode a,b,slow=head,fast=head;
        while (fast.next!=null && fast.next.next!=null) {
            slow=slow.next;
            fast=fast.next.next;
        }
        a=head; b=slow.next;
        slow.next=null;
        a=mergeSort(a);
        b=mergeSort(b);
        ListNode result=merge(a,b);
        a=null;b=null;
        return result;
    }
    public static void print(ListNode head) {
        while (head!=null) {
            System.out.print(head.data+" ");
            head=head.next;
        }
        System.out.println();
    }
    public static void main(String[] args) {
        ListNode head=new ListNode(10);
        ListNode a=new ListNode(34);
        ListNode b=new ListNode(54);
        ListNode c=new ListNode(93);
        ListNode d=new ListNode(12);
        head.next=a; a.next=b; b.next=c; c.next=d;
        head=mergeSort(head);
        print(head);
    }
}
