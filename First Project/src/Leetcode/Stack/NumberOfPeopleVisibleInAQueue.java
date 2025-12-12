package Leetcode.Stack;

public class NumberOfPeopleVisibleInAQueue {
    public static void main(String[] args) {
        int[] arr={10,6,8,5,11,9};
        int[] result=new int[arr.length];
        for (int i=0;i<arr.length;i++) {
            int max=0,count=0;
            for (int j=i+1;j<arr.length;j++) {
                if (Math.min(arr[i],arr[j])>max) {
                    count++;
                    max=Math.max(arr[j],max);
                }
            }
            result[i]=count;
        }
        for (int ele:result) System.out.print(ele+" ");
    }
}
