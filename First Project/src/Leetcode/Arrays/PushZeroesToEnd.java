package Leetcode.Arrays;

public class PushZeroesToEnd {
    public static void main(String[] args) {
        int[] arr={1,0,4,0,2,-40,100,0,5};
//        int[] ans=new int[arr.length];
//        int j=0;
//        for (int i=0;i<arr.length;i++) {
//            if (arr[i]!=0) {
//                ans[j]=arr[i];
//                j++;
//            }
//        }
        // Method-2 Bubble Sort
        int n=arr.length;
        int noOfZeroes=0;
        for (int i=0;i<arr.length;i++) {
            if (arr[i]==0) noOfZeroes++;
        }
        for (int i=0;i<noOfZeroes;i++) {
            for (int j=0;j<n-1-i;j++) {
                if (arr[j]==0) {
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        for (int ele:arr) {
            System.out.print(ele+" ");
        }
    }
}
