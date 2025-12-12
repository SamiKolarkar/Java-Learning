package Leetcode.LinkedList;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

//class Compare implements Comparator<ListNode> {
//    @Override
//    public int compare(ListNode o1, ListNode o2) {
//        if (o1.data>=o2.data) return 0;
//        else return -1;
//    }
//}

public class SortList {
    public static void main(String[] args) {
        ListNode head=new ListNode(10);
        ListNode a=new ListNode(34);
        ListNode b=new ListNode(54);
        ListNode c=new ListNode(93);
        ListNode d=new ListNode(12);
        head.next=a; a.next=b; b.next=c; c.next=d;
//        ArrayList<ListNode> arr=new ArrayList<>();
//        ListNode temp=head;
//        while (temp!=null) {
//            arr.add(temp);
//            temp=temp.next;
//        }
//        Compare c1=new Compare();
//        arr.sort(c1);
//        for (ListNode ele:arr) System.out.print(ele.data+" ");
//        System.out.println();
//        head=arr.get(0);
//        ListNode t=head;
//        for (int i=1;i<=arr.size()-2;i++) {
//            t.next=arr.get(i);
//            t=t.next;
//        }
//        t.next=arr.get(arr.size()-1);
//        t=t.next;
//        t.next=null;
//        t=head;
//        while (t!=null) {
//            System.out.print(t.data+" ");
//            t=t.next;
//        }
        ListNode temp=head;
        while (temp!=null) {
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
        ListNode fast=head,slow=head;
        while (fast.next!=null && fast.next.next!=null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        ListNode l1=head,l2=slow.next;
        slow.next=null;
        while (l1!=null) {
            System.out.print(l1.data+" ");
            l1=l1.next;
        }
        System.out.println();
        while (l2!=null) {
            System.out.print(l2.data+" ");
            l2=l2.next;
        }
    }
}
