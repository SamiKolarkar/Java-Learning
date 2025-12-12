package Assignments.BinarySearch;

public class Q4 {
    public static void main(String[] args) {
        int[] arr= {1,2,3,4,5,5};
        int n=arr.length;
        int ele=0;
        int low=0,hi=n-1;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]==mid) {
                ele = arr[mid];
                hi = mid - 1;
            } else low=mid+1;
        }
        System.out.println(ele);
    }
}
