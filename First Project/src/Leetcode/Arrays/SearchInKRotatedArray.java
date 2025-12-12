package Leetcode.Arrays;

public class SearchInKRotatedArray {
    public static int bs(int[] arr,int low,int hi,int target) {
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]==target) return mid;
            else if (arr[mid]<target) low=mid+1;
            else if (arr[mid]>target) hi=mid-1;
        }
        return -1;
    }
    public static void main(String[] args) {
        int[] arr = {1};
        int target = 1;
        // Method-1
//        if (arr.length<=2) {
//            boolean flag=false;
//            int idx=-1;
//            for (int i=0;i<arr.length;i++) {
//                if (arr[i]==target) {
//                    idx=i;
//                    flag=true;break;
//                }
//            }
//            if (flag) System.out.println(idx);
//            else System.out.println(-1);
//        } else {
//            int p = -1;
//            int low = 0, hi = arr.length - 1;
//            while (low <= hi) {
//                int mid = low + (hi - low) / 2;
//                if (arr[mid] > arr[mid - 1] && arr[mid] > arr[mid + 1]) {
//                    p = mid;
//                    break;
//                } else if (arr[mid] < arr[mid - 1] && arr[mid] < arr[mid + 1]) {
//                    p = mid - 1;
//                    break;
//                } else if (arr[mid] > arr[mid - 1] && arr[mid] < arr[mid + 1]) {
//                    if (arr[mid] > arr[arr.length - 1]) low = mid + 1;
//                    else hi = mid - 1;
//                }
//            }
//            if (p == -1) {
//                System.out.println(bs(arr, 0, arr.length - 1, target));
//            }
//            int left = bs(arr, 0, p, target);
//            if (left != -1) System.out.println(left);
//            int right = bs(arr, p + 1, arr.length - 1, target);
//            if (right != -1) System.out.println(right);
//        }

        //Method-2
        int low=0,hi=arr.length-1;
        int p=-1;
        while (low<=hi) {
            int mid=low+(hi-low)/2;
            if (arr[mid]==target) {
                p=mid;break;
            } else if (arr[mid]<=arr[hi]) { // I am in right sorted array
                if (target<=arr[hi] && target>=arr[mid]) low=mid+1; // Check whether it is in left sorted array
                                                                         // otherwise move right
                else hi=mid-1;
            } else {//if (arr[mid]>arr[hi])  // I am in left sorted array
                if (target>=arr[low] && target<=arr[mid]) hi=mid-1;
                else low=mid+1;
            }
        }
        System.out.println(p);
    }
}
