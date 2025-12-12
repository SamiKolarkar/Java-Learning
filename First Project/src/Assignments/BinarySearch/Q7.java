package Assignments.BinarySearch;

public class Q7 {
    public static void main(String[] args) {
        int[] arr={9,7,6,5,4,2};
        int target=4;
        int low=0,hi=arr.length-1;
        boolean check=false;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]==target) {
                check=true;
                break;
            } else if (arr[mid]>target) low=mid+1;
            else if (arr[mid]<target) hi=mid-1;
        }
        if (check) System.out.println(">Target exist");
        else System.out.println(">Target does not exist");
    }
}
