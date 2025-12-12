package BinarySearch;

public class bs {
    public static void main(String[] args) {
        int[] arr={10,23,46,89,91,97,107,140,264};
        int n=arr.length;
        int target=106;
        int low=0,hi=n-1;
        boolean check=false; //false means not possible
        while (low<=hi) {
            int mid=(low+hi)/2;
            if (arr[mid]==target) {
                check = true;break;
            }
            else if (arr[mid]< target) low=mid+1;
            else if (arr[mid]>target) hi=mid-1;
        }
        if (check) System.out.println(">Target Found");
        else System.out.println(">Target Not Found");
    }
}
