package Leetcode.Arrays;

public class FirstAndLastPositionOfAnElementInSortedArray {
    public static void main(String[] args) {
        int[] arr={5,7,7,8,8,10};
        int n=arr.length;
        int x=10,lb=n;
        int low=0,hi=n-1;
        boolean check=false;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]==x) {
                check=true;break;
            } else if (arr[mid]<x) low=mid+1;
            else if (arr[mid]>x) hi=mid-1;
        }
        low=0;hi=n-1;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]>=x) {
                lb=Math.min(lb,mid);hi=mid-1;
            } else low=mid+1;
        }
        int ub =n;
        low=0;hi=n-1;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]>x) {
                ub =Math.min(ub,mid);hi=mid-1;
            } else low=mid+1;
        }
        System.out.println(lb+" "+(ub-1));
    }
}
