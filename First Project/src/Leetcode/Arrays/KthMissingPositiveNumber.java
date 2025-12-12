package Leetcode.Arrays;

public class KthMissingPositiveNumber {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,7,11};
        int k=1;
        int low=0,hi=arr.length-1;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            int missed=arr[mid]-(mid+1);
            if (missed<k) low=mid+1;
            else hi=mid-1;
        }
        System.out.println(k+hi);
        //OR System.out.println(k+low-1);
    }
}
