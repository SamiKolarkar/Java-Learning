package Leetcode.Arrays;

public class CapacityToShipPackagesWithinDDays {
    public static boolean IsValid(int[] arr,int mid,int days) {
        int D=1;
        int load=0;
        //Method-1
//        for (int i=0;i<arr.length;i++) {
//            if (load + arr[i] <= mid) load+=arr[i];
//            else {
//                load=arr[i];
//                D++;
//            }
//        }
//        if (D>days) return false;
//        else return true;

        for (int i=0;i<arr.length;i++) {
            load+=arr[i];
            if (load>mid) {
                load=arr[i];
                D++;
            }
        }
        return D<=days;
    }
    public static void main(String[] args) {
        int[] arr={3,2,2,4,1,4};
        int days=6,n=arr.length;
        int low=Integer.MAX_VALUE,hi=0;
        for (int i=0;i<n;i++) {
            low=Math.min(low,arr[i]);
            hi+=arr[i];
        }
        int cap=hi;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (IsValid(arr,mid,days)) {
                cap=mid;hi=mid-1;
            } else low=mid+1;
        }
        System.out.println(cap);
    }
}
