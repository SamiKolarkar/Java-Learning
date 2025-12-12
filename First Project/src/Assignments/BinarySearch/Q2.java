package Assignments.BinarySearch;

public class Q2 {
    public static void main(String[] args) {
        int[] arr={0,0,1,1,1,1,1};
        int n=arr.length;
        int low=0,hi=n-1;
        int noOfOnes=0;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]==1) {
                noOfOnes += hi - mid + 1;
                hi = mid - 1;
            } else low=mid+1;
        }
        System.out.println(noOfOnes);
    }
}
