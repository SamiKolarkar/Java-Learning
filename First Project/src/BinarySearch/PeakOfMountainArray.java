package BinarySearch;

public class PeakOfMountainArray {
    public static void main(String[] args) {
        int[] arr={3,4,5,1};
        int n=arr.length;
        int low=0,hi=n-1;
        int peakidx=-1;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]>arr[mid+1] && arr[mid]>arr[mid-1]) {
                peakidx=mid;
                break;
            }
            else if (arr[mid]<arr[mid+1]) low=mid+1;
            else if (arr[mid]<arr[mid-1]) hi=mid-1;
        }
        System.out.println(peakidx);
    }
}
