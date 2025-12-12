package BinarySearch;

public class UpperBound {
    public static void main(String[] args) {
        int[] arr={10,20,30,30,40,50,60,70};
        int n=arr.length;
        int x=30,ub =n;
        int low=0,hi=n-1;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]>x) {
                ub =Math.min(ub,mid);hi=mid-1;
            } else low=mid+1;
        }
        System.out.println(ub);
    }
}
